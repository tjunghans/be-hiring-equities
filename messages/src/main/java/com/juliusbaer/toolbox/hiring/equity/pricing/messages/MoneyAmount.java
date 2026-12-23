package com.juliusbaer.toolbox.hiring.equity.pricing.messages;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public class MoneyAmount {
    public final BigDecimal amount;
    public final String ccy;

    public MoneyAmount(@JsonProperty("amount") BigDecimal amount,
                       @JsonProperty("ccy") String ccy) {
        this.amount = amount;
        this.ccy = ccy;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCcy() {
        return ccy;
    }

    @Override
    public String toString() {
        return "MoneyAmount{" +
                "amount=" + amount +
                ", ccy='" + ccy + '\'' +
                '}';
    }
}
