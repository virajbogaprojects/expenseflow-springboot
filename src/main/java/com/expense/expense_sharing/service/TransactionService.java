package com.expense.expense_sharing.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.expense.expense_sharing.entity.Transaction;
import com.expense.expense_sharing.exception.ResourceNotFoundException;
import com.expense.expense_sharing.repository.TransactionRepository;
import com.expense.expense_sharing.repository.UserRepository;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository){ this.transactionRepository=transactionRepository; this.userRepository=userRepository; }
    public List<Transaction> getAll(){ return transactionRepository.findAll(); }
    public Transaction getById(Integer id){ return transactionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Transaction not found: " + id)); }
    public Transaction create(Transaction t){
        if(!userRepository.existsById(t.getPayerId())) throw new ResourceNotFoundException("Payer not found: " + t.getPayerId());
        if(!userRepository.existsById(t.getReceiverId())) throw new ResourceNotFoundException("Receiver not found: " + t.getReceiverId());
        t.setTransactionId(null); return transactionRepository.save(t);
    }
}
