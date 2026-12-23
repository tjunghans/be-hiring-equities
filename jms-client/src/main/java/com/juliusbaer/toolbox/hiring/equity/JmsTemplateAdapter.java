package com.juliusbaer.toolbox.hiring.equity;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.juliusbaer.toolbox.hiring.equity.JsonTextMessageCreator;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.JsonMessage;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.RetrieveCustomersReply;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.RetrieveCustomersRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;

import jakarta.jms.JMSException;
import jakarta.jms.TextMessage;
import java.io.IOException;


public class JmsTemplateAdapter {
    private final JmsTemplate jmsTemplate;
    private final ObjectMapper om;

    public JmsTemplateAdapter(JmsTemplate jmsTemplate, ObjectMapper om) {
        this.jmsTemplate = jmsTemplate;
        this.om = om;
    }

    public <Reply extends JsonMessage, Request extends JsonMessage> Reply sendAndReceive(String destination, Request req) {
        TextMessage message = (TextMessage) jmsTemplate.sendAndReceive(destination, new JsonTextMessageCreator(om, req));
        try {
            return (Reply) om.readValue(message.getText(), JsonMessage.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
