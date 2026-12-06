package com.expense.expense_sharing.entity;

import java.math.BigDecimal;
import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "expenses")
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_id")
    private Integer expenseId;

    @Column(name = "paid_by", nullable = false)
    private Integer paidBy;

    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "expense_date", insertable = false, updatable = false)
    private Timestamp expenseDate;

    public Expense() {}
    public Expense(Integer paidBy, BigDecimal amount, String description){ this.paidBy=paidBy; this.amount=amount; this.description=description; }
    public Integer getExpenseId(){ return expenseId; }
    public void setExpenseId(Integer expenseId){ this.expenseId=expenseId; }
    public Integer getPaidBy(){ return paidBy; }
    public void setPaidBy(Integer paidBy){ this.paidBy=paidBy; }
    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount=amount; }
    public String getDescription(){ return description; }
    public void setDescription(String description){ this.description=description; }
    public Timestamp getExpenseDate(){ return expenseDate; }
    public void setExpenseDate(Timestamp expenseDate){ this.expenseDate=expenseDate; }
}
