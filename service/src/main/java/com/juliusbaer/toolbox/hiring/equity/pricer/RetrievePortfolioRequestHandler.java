package com.juliusbaer.toolbox.hiring.equity.pricer;

import com.juliusbaer.toolbox.hiring.equity.pricing.messages.Position;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.RetrievePortfolioReply;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.RetrievePortfolioRequest;
import com.juliusbaer.toolbox.hiring.equity.pricing.messages.Stock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import static java.util.Arrays.asList;

@Component
public class RetrievePortfolioRequestHandler {
    private static final Logger log = LoggerFactory.getLogger(RetrievePortfolioRequestHandler.class);
    private static final Random random = new Random();

    @Autowired
    private StockCache stockCache;

    @JmsListener(destination = "portfolio", concurrency = "3-5")
    public RetrievePortfolioReply portfolio(RetrievePortfolioRequest request) {
        log.info("Received <" + request + ">");

        try {
            Thread.sleep(random.nextInt(3000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        Set<Position> portfolio = stockCache.getStocks().stream()
                .skip(random.nextInt(20000))
                .limit(random.nextInt(25))
                .map(s -> new Position(random.nextInt(5000), s))
                .collect(Collectors.toSet());

        return new RetrievePortfolioReply(request.customer, portfolio);

    }
}