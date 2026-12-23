package com.juliusbaer.toolbox.hiring.equity.pricing.messages;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Error implements JsonMessage {
    public final String reason;

    @JsonCreator
    public Error(@JsonProperty("reason") String reason) {
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "Error{" +
                "reason='" + reason + '\'' +
                '}';
    }
}
