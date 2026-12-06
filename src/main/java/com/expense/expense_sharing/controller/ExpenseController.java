package com.expense.expense_sharing.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.expense.expense_sharing.dto.BalanceItem;
import com.expense.expense_sharing.dto.ExpenseSplitRequest;
import com.expense.expense_sharing.entity.Expense;
import com.expense.expense_sharing.entity.ExpenseSplit;
import com.expense.expense_sharing.service.ExpenseService;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;
    public ExpenseController(ExpenseService expenseService){ this.expenseService=expenseService; }
    @GetMapping public List<Expense> getAll(){ return expenseService.getAllExpenses(); }
    @GetMapping("/{id}") public Expense getById(@PathVariable Integer id){ return expenseService.getExpenseById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Expense create(@RequestBody Expense expense){ return expenseService.createExpense(expense); }
    @PutMapping("/{id}") public Expense update(@PathVariable Integer id,@RequestBody Expense expense){ return expenseService.updateExpense(id,expense); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Integer id){ expenseService.deleteExpense(id); }
    @PostMapping("/split/equal") @ResponseStatus(HttpStatus.CREATED) public Expense equalSplit(@RequestBody ExpenseSplitRequest request){ return expenseService.createEqualSplit(request); }
    @PostMapping("/split/exact") @ResponseStatus(HttpStatus.CREATED) public Expense exactSplit(@RequestBody ExpenseSplitRequest request){ return expenseService.createExactSplit(request); }
    @PostMapping("/split/percentage") @ResponseStatus(HttpStatus.CREATED) public Expense percentageSplit(@RequestBody ExpenseSplitRequest request){ return expenseService.createPercentageSplit(request); }
    @GetMapping("/{id}/splits") public List<ExpenseSplit> getSplits(@PathVariable Integer id){ return expenseService.getSplits(id); }
    @GetMapping("/balances") public List<BalanceItem> balances(){ return expenseService.getBalances(); }
}
