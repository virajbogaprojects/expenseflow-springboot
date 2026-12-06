package com.expense.expense_sharing.dto;

import java.math.BigDecimal;
import java.util.List;

public class ExpenseSplitRequest {
    private Integer paidBy;
    private BigDecimal amount;
    private String description;
    private List<Integer> participants;
    private List<BigDecimal> exactAmounts;
    private List<Double> percentages;

    public Integer getPaidBy(){ return paidBy; }
    public void setPaidBy(Integer paidBy){ this.paidBy=paidBy; }
    public BigDecimal getAmount(){ return amount; }
    public void setAmount(BigDecimal amount){ this.amount=amount; }
    public String getDescription(){ return description; }
    public void setDescription(String description){ this.description=description; }
    public List<Integer> getParticipants(){ return participants; }
    public void setParticipants(List<Integer> participants){ this.participants=participants; }
    public List<BigDecimal> getExactAmounts(){ return exactAmounts; }
    public void setExactAmounts(List<BigDecimal> exactAmounts){ this.exactAmounts=exactAmounts; }
    public List<Double> getPercentages(){ return percentages; }
    public void setPercentages(List<Double> percentages){ this.percentages=percentages; }
}
