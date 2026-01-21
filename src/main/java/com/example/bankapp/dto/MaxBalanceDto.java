package com.example.bankapp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class MaxBalanceDto {

    private Long musteriId;
    private LocalDate date;
    private BigDecimal amount;

    public MaxBalanceDto() {
    }

    public MaxBalanceDto(Long musteriId, LocalDate date, BigDecimal amount) {
        this.musteriId = musteriId;
        this.date = date;
        this.amount = amount;
    }

    public Long getMusteriId() {
        return musteriId;
    }

    public void setMusteriId(Long musteriId) {
        this.musteriId = musteriId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

}
