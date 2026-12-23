package com.juliusbaer.toolbox.hiring.equity.pricing.messages;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class RetrievePortfolioRequest implements JsonMessage {
    public final Customer customer;

    @JsonCreator
    public RetrievePortfolioRequest(@JsonProperty("customer") Customer customer) {
        this.customer = customer;
    }

    @Override
    public String toString() {
        return "RetrievePortfolioRequest{" +
                "customer=" + customer +
                '}';
    }
}
