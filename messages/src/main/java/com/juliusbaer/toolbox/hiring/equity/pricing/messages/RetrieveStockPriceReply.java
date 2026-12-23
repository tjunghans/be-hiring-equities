package com.juliusbaer.toolbox.hiring.equity.pricing.messages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RetrieveStockPriceReply implements JsonMessage {
    public final Stock stock;
    public final MoneyAmount price;

    @JsonCreator
    public RetrieveStockPriceReply(@JsonProperty("stock") Stock stock,
                                   @JsonProperty("price") MoneyAmount price) {
        this.stock = stock;
        this.price = price;
    }

    @Override
    public String toString() {
        return "RetrieveStockPriceReply{" +
                "stock=" + stock +
                ", price=" + price +
                '}';
    }
}
