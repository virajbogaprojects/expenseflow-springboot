package com.expense.expense_sharing.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.expense.expense_sharing.dto.BalanceItem;
import com.expense.expense_sharing.dto.ExpenseSplitRequest;
import com.expense.expense_sharing.entity.Expense;
import com.expense.expense_sharing.entity.ExpenseSplit;
import com.expense.expense_sharing.exception.ResourceNotFoundException;
import com.expense.expense_sharing.repository.ExpenseRepository;
import com.expense.expense_sharing.repository.ExpenseSplitRepository;
import com.expense.expense_sharing.repository.UserRepository;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseSplitRepository splitRepository;
    private final UserRepository userRepository;

    public ExpenseService(ExpenseRepository expenseRepository, ExpenseSplitRepository splitRepository, UserRepository userRepository){
        this.expenseRepository=expenseRepository; this.splitRepository=splitRepository; this.userRepository=userRepository;
    }

    public List<Expense> getAllExpenses(){ return expenseRepository.findAll(); }
    public Expense getExpenseById(Integer id){ return expenseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Expense not found: " + id)); }

    public Expense createExpense(Expense expense){
        validateUser(expense.getPaidBy());
        return expenseRepository.save(expense);
    }

    public Expense updateExpense(Integer id, Expense input){
        Expense expense=getExpenseById(id);
        validateUser(input.getPaidBy());
        expense.setPaidBy(input.getPaidBy()); expense.setAmount(input.getAmount()); expense.setDescription(input.getDescription());
        return expenseRepository.save(expense);
    }

    @Transactional
    public void deleteExpense(Integer id){
        getExpenseById(id);
        splitRepository.deleteByExpenseId(id);
        expenseRepository.deleteById(id);
    }

    @Transactional
    public Expense createEqualSplit(ExpenseSplitRequest request){
        validateBaseSplitRequest(request);
        if(request.getParticipants()==null || request.getParticipants().isEmpty()) throw new IllegalArgumentException("participants must not be empty");
        request.getParticipants().forEach(this::validateUser);
        Expense expense=expenseRepository.save(new Expense(request.getPaidBy(), request.getAmount(), request.getDescription()));
        BigDecimal share=request.getAmount().divide(BigDecimal.valueOf(request.getParticipants().size()),2,RoundingMode.HALF_UP);
        List<ExpenseSplit> splits=new ArrayList<>();
        for(Integer userId: request.getParticipants()) splits.add(new ExpenseSplit(expense.getExpenseId(), userId, share));
        splitRepository.saveAll(splits);
        return expense;
    }

    @Transactional
    public Expense createExactSplit(ExpenseSplitRequest request){
        validateBaseSplitRequest(request);
        if(request.getParticipants()==null || request.getExactAmounts()==null || request.getParticipants().size()!=request.getExactAmounts().size()) throw new IllegalArgumentException("participants and exactAmounts must have the same size");
        request.getParticipants().forEach(this::validateUser);
        BigDecimal sum=request.getExactAmounts().stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        if(sum.compareTo(request.getAmount())!=0) throw new IllegalArgumentException("Exact split amounts must equal total amount");
        Expense expense=expenseRepository.save(new Expense(request.getPaidBy(), request.getAmount(), request.getDescription()));
        List<ExpenseSplit> splits=new ArrayList<>();
        for(int i=0;i<request.getParticipants().size();i++) splits.add(new ExpenseSplit(expense.getExpenseId(), request.getParticipants().get(i), request.getExactAmounts().get(i)));
        splitRepository.saveAll(splits); return expense;
    }

    @Transactional
    public Expense createPercentageSplit(ExpenseSplitRequest request){
        validateBaseSplitRequest(request);
        if(request.getParticipants()==null || request.getPercentages()==null || request.getParticipants().size()!=request.getPercentages().size()) throw new IllegalArgumentException("participants and percentages must have the same size");
        request.getParticipants().forEach(this::validateUser);
        double totalPct=request.getPercentages().stream().mapToDouble(Double::doubleValue).sum();
        if(Math.abs(totalPct-100.0)>0.001) throw new IllegalArgumentException("Percentages must total 100");
        Expense expense=expenseRepository.save(new Expense(request.getPaidBy(), request.getAmount(), request.getDescription()));
        List<ExpenseSplit> splits=new ArrayList<>();
        for(int i=0;i<request.getParticipants().size();i++){
            BigDecimal owed=request.getAmount().multiply(BigDecimal.valueOf(request.getPercentages().get(i))).divide(BigDecimal.valueOf(100),2,RoundingMode.HALF_UP);
            splits.add(new ExpenseSplit(expense.getExpenseId(), request.getParticipants().get(i), owed));
        }
        splitRepository.saveAll(splits); return expense;
    }

    public List<ExpenseSplit> getSplits(Integer expenseId){ getExpenseById(expenseId); return splitRepository.findByExpenseId(expenseId); }

    public List<BalanceItem> getBalances(){
        List<BalanceItem> result=new ArrayList<>();
        for(Expense expense: expenseRepository.findAll()){
            for(ExpenseSplit split: splitRepository.findByExpenseId(expense.getExpenseId())){
                if(!split.getUserId().equals(expense.getPaidBy())) result.add(new BalanceItem(split.getUserId(), expense.getPaidBy(), split.getAmountOwed()));
            }
        }
        return result;
    }

    private void validateBaseSplitRequest(ExpenseSplitRequest r){
        if(r.getPaidBy()==null || r.getAmount()==null || r.getAmount().compareTo(BigDecimal.ZERO)<=0) throw new IllegalArgumentException("paidBy and a positive amount are required");
        validateUser(r.getPaidBy());
    }
    private void validateUser(Integer id){ if(id==null || !userRepository.existsById(id)) throw new ResourceNotFoundException("User not found: " + id); }
}
