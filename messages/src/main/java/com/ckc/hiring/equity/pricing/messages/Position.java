package com.ckc.hiring.equity.pricing.messages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class Position {
    public final Integer number;
    public final Stock stock;

    @JsonCreator
    public Position(@JsonProperty("number") Integer number,
            @JsonProperty("stock") Stock stock) {
        this.number = number;
        this.stock = stock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Position that = (Position) o;
        return Objects.equals(number, that.number) &&
                Objects.equals(stock, that.stock);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, stock);
    }

    @Override
    public String toString() {
        return "Position{" +
                "number=" + number +
                ", stock=" + stock +
                '}';
    }
}
