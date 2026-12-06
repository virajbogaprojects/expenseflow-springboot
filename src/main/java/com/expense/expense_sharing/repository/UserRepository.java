package com.expense.expense_sharing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.expense.expense_sharing.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {}
