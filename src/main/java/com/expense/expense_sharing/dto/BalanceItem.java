package com.expense.expense_sharing.dto;

import java.math.BigDecimal;

public class BalanceItem {
    private Integer debtorId;
    private Integer creditorId;
    private BigDecimal amount;

    public BalanceItem() {}
    public BalanceItem(Integer debtorId, Integer creditorId, BigDecimal amount){ this.debtorId=debtorId; this.creditorId=creditorId; this.amount=amount; }
    public Integer getDebtorId(){ return debtorId; }
    public void setDebtorId(Integer debtorId){ this.debtorId=debtorId; }
    public Integer getCreditorId(){ return creditorId; }
    public void setCreditorId(Integer creditorId){ this.creditorId=creditorId; }
    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount=amount; }
}
