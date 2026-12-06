package com.expense.expense_sharing.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "expense_split")
public class ExpenseSplit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "split_id")
    private Integer splitId;

    @Column(name = "expense_id", nullable = false)
    private Integer expenseId;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "amount_owed", nullable = false, precision = 10, scale = 2)
    private BigDecimal amountOwed;

    public ExpenseSplit() {}
    public ExpenseSplit(Integer expenseId, Integer userId, BigDecimal amountOwed){ this.expenseId=expenseId; this.userId=userId; this.amountOwed=amountOwed; }
    public Integer getSplitId(){ return splitId; }
    public void setSplitId(Integer splitId){ this.splitId=splitId; }
    public Integer getExpenseId(){ return expenseId; }
    public void setExpenseId(Integer expenseId){ this.expenseId=expenseId; }
    public Integer getUserId(){ return userId; }
    public void setUserId(Integer userId){ this.userId=userId; }
    public BigDecimal getAmountOwed(){ return amountOwed; }
    public void setAmountOwed(BigDecimal amountOwed){ this.amountOwed=amountOwed; }
}
