package com.expense.expense_sharing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.expense.expense_sharing.entity.Expense;

public interface ExpenseRepository extends JpaRepository<Expense, Integer> {}
