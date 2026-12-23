package com.juliusbaer.toolbox.hiring.equity.pricing.messages;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

public class RetrieveCustomersRequest implements JsonMessage {

    @JsonCreator
    public RetrieveCustomersRequest() {
    }

    @Override
    public String toString() {
        return "RetrieveCustomersRequest{}";
    }
}
