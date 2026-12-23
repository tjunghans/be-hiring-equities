package com.juliusbaer.toolbox.hiring.equity.pricer;

import com.juliusbaer.toolbox.hiring.equity.pricing.messages.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import static java.math.BigDecimal.ROUND_HALF_EVEN;

@Component
public class RetrieveStockPriceRequestHandler {
    private static final Logger log = LoggerFactory.getLogger(RetrieveStockPriceRequestHandler.class);
    private static final Random random = new Random();
    private static final List<String> CCYS = Arrays.asList("EUR", "USD", "CHF", "GBP");
    private final AtomicInteger counter = new AtomicInteger();


    @JmsListener(destination = "stockPrice", concurrency = "3-5")
    public JsonMessage portfolio(RetrieveStockPriceRequest request) {
        log.info("Received <" + request + ">");

        try {
            Thread.sleep(random.nextInt(1000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if (counter.incrementAndGet() % 400 == 0) {
            return new com.juliusbaer.toolbox.hiring.equity.pricing.messages.Error("Unable to fetch price");
        }


        MoneyAmount stockPrice = new MoneyAmount(
                new BigDecimal(random.nextDouble() * 100)
                        .setScale(2, ROUND_HALF_EVEN),
                CCYS.get(random.nextInt(4)));


        return new RetrieveStockPriceReply(request.stock, stockPrice);

    }
}