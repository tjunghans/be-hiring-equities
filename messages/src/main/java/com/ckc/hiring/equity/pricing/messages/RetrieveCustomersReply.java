package com.ckc.hiring.equity.pricing.messages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.Set;

public class RetrieveCustomersReply implements JsonMessage {
    public final Set<Customer> customers;

    @JsonCreator
    public RetrieveCustomersReply(@JsonProperty("customers") Set<Customer> customers) {
        this.customers = customers;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        RetrieveCustomersReply that = (RetrieveCustomersReply) o;
        return Objects.equals(customers, that.customers);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customers);
    }

    @Override
    public String toString() {
        return "RetrieveCustomersReply{" +
                "customers=" + customers +
                '}';
    }
}
