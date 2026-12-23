package com.juliusbaer.toolbox.hiring.equity.pricer;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.JsonMessage;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.RetrieveCustomersRequest;
import org.springframework.jms.support.converter.MessageConversionException;
import org.springframework.jms.support.converter.MessageConverter;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.jms.Session;
import jakarta.jms.TextMessage;
import java.io.IOException;

public class JsonMessageConverter implements MessageConverter {
    private final ObjectMapper om;

    public JsonMessageConverter(ObjectMapper om) {
        this.om = om;
    }

    @Override
    public Message toMessage(Object object, Session session) throws JMSException, MessageConversionException {
        try {
            return session.createTextMessage(om.writeValueAsString(object));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public Object fromMessage(Message message) throws JMSException, MessageConversionException {
        try {
            return om.readValue(((TextMessage)message).getText(), JsonMessage.class);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
