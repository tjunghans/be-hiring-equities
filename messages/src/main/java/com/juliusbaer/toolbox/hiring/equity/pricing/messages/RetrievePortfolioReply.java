package com.juliusbaer.toolbox.hiring.equity.pricing.messages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Set;

public class RetrievePortfolioReply implements JsonMessage {
    public final Customer customer;
    public final Set<Position> portfolio;

    @JsonCreator
    public RetrievePortfolioReply(@JsonProperty("customer") Customer customer,
                                  @JsonProperty("portfolio") Set<Position> portfolio) {
        this.customer = customer;
        this.portfolio = portfolio;
    }

    @Override
    public String toString() {
        return "RetrievePortfolioReply{" +
                "customer=" + customer +
                ", portfolio=" + portfolio +
                '}';
    }
}
