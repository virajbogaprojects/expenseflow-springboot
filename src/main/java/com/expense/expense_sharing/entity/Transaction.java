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
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Integer transactionId;

    @Column(name = "payer_id", nullable = false)
    private Integer payerId;

    @Column(name = "receiver_id", nullable = false)
    private Integer receiverId;

    @Column(name = "amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(name = "transaction_date", insertable = false, updatable = false)
    private Timestamp transactionDate;

    public Transaction() {}
    public Integer getTransactionId(){ return transactionId; }
    public void setTransactionId(Integer transactionId){ this.transactionId=transactionId; }
    public Integer getPayerId(){ return payerId; }
    public void setPayerId(Integer payerId){ this.payerId=payerId; }
    public Integer getReceiverId(){ return receiverId; }
    public void setReceiverId(Integer receiverId){ this.receiverId=receiverId; }
    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount=amount; }
    public Timestamp getTransactionDate(){ return transactionDate; }
    public void setTransactionDate(Timestamp transactionDate){ this.transactionDate=transactionDate; }
}
