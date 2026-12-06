package com.expense.expense_sharing.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.expense.expense_sharing.entity.ExpenseSplit;

public interface ExpenseSplitRepository extends JpaRepository<ExpenseSplit, Integer> {
    List<ExpenseSplit> findByExpenseId(Integer expenseId);
    void deleteByExpenseId(Integer expenseId);
}
