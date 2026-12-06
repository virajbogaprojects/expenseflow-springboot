package com.expense.expense_sharing.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.expense.expense_sharing.entity.Transaction;
import com.expense.expense_sharing.service.TransactionService;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService){ this.transactionService=transactionService; }
    @GetMapping public List<Transaction> getAll(){ return transactionService.getAll(); }
    @GetMapping("/{id}") public Transaction getById(@PathVariable Integer id){ return transactionService.getById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Transaction create(@RequestBody Transaction transaction){ return transactionService.create(transaction); }
}
