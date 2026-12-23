package com.juliusbaer.toolbox.hiring.equity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.JsonMessage;
import org.springframework.jms.core.MessageCreator;

import jakarta.jms.DeliveryMode;
import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.Session;

public class JsonTextMessageCreator implements MessageCreator {
    private final ObjectMapper om;
    private final JsonMessage message;

    public JsonTextMessageCreator(ObjectMapper om, JsonMessage message) {
        this.om = om;
        this.message = message;
    }

    @Override
    public Message createMessage(Session session) throws JMSException {
        try {
            Message msg = session.createTextMessage(om.writeValueAsString(message));
            msg.setJMSDeliveryMode(DeliveryMode.NON_PERSISTENT);
            return msg;
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
