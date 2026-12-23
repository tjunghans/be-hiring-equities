package com.juliusbaer.toolbox.hiring.equity.pricer;

import com.juliusbaer.toolbox.hiring.equity.pricing.messages.Customer;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.RetrieveCustomersReply;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.RetrieveCustomersRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.support.JmsHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashSet;

import static java.util.Arrays.asList;

@Component
public class RetrieveCustomerRequestHandler {
    private static final Logger log = LoggerFactory.getLogger(RetrieveCustomerRequestHandler.class);

    @JmsListener(destination = "customer")
    public RetrieveCustomersReply customers(RetrieveCustomersRequest request) {
        log.info("Received <" + request + ">");

        return new RetrieveCustomersReply(new HashSet<>(
                asList(new Customer("John", "Doe"),
                        new Customer("Bart", "Simpson"),
                        new Customer("Mario", "Kempes"),
                        new Customer("Christiano", "Ronaldo"),
                        new Customer("Mario", "Gomez"),
                        new Customer("Toni", "Kroos"),
                        new Customer("Peter", "Stöger"),
                        new Customer("Toni", "Polster")
                        )));
    }
}