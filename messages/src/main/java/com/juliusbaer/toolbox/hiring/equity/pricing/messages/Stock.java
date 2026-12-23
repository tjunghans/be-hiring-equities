package com.juliusbaer.toolbox.hiring.equity.pricing.messages;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class Stock {
    public final String symbol;
    public final String name;
    public final String exchange;

    @JsonCreator
    public Stock(@JsonProperty("symbol") String symbol,
                 @JsonProperty("name") String name,
                 @JsonProperty("exchange") String exchange) {
        this.symbol = symbol;
        this.name = name;
        this.exchange = exchange;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Stock stock = (Stock) o;
        return Objects.equals(symbol, stock.symbol) &&
                Objects.equals(name, stock.name) &&
                Objects.equals(exchange, stock.exchange);
    }

    @Override
    public int hashCode() {
        return Objects.hash(symbol, name, exchange);
    }

    @Override
    public String toString() {
        return "Stock{" +
                "symbol='" + symbol + '\'' +
                ", name='" + name + '\'' +
                ", exchange='" + exchange + '\'' +
                '}';
    }
}
