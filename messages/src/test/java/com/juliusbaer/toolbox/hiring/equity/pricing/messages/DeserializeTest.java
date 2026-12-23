package com.juliusbaer.toolbox.hiring.equity.pricing.messages;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DeserializeTest {

    @Test
    public void deserialize() throws IOException {
        ObjectMapper om = new ObjectMapper();

        String jsonString = om.writeValueAsString(new RetrievePortfolioRequest(new Customer("John", "Doe")));

        JsonMessage object = om.readValue(jsonString, JsonMessage.class);
        assertTrue(object instanceof RetrievePortfolioRequest);
    }

}