package com.juliusbaer.toolbox.hiring.equity;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.activemq.ActiveMQConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.core.JmsTemplate;

import jakarta.jms.ConnectionFactory;

@Configuration
public class ServiceCommunicationConfig {

    @Bean
    public ServiceAdapter serviceAdapter() {
        ConnectionFactory connectionFactory = new ActiveMQConnectionFactory("tcp://localhost:61616");
        JmsTemplate jmsTemplate = new JmsTemplate(connectionFactory);
        jmsTemplate.setReceiveTimeout(15000L);
        JmsTemplateAdapter jmsTemplateAdapter = new JmsTemplateAdapter(jmsTemplate, new ObjectMapper());
        return new ServiceAdapter(jmsTemplateAdapter);
    }
}
