package com.juliusbaer.toolbox.hiring.equity.pricing.messages;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RetrieveStockPriceRequest implements JsonMessage {
    public final Stock stock;

    public RetrieveStockPriceRequest(@JsonProperty("stock") Stock stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "RetrieveStockPriceRequest{" +
                "stock=" + stock +
                '}';
    }
}
