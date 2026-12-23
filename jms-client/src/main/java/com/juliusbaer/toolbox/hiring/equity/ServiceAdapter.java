package com.juliusbaer.toolbox.hiring.equity;


import com.juliusbaer.toolbox.hiring.equity.pricing.messages.*;

import java.util.Set;

public class ServiceAdapter {
    private final JmsTemplateAdapter jmsTemplateAdapter;

    public ServiceAdapter(JmsTemplateAdapter jmsTemplateAdapter) {
        this.jmsTemplateAdapter = jmsTemplateAdapter;
    }

    public Set<Customer> retrieveCustomers() {
        RetrieveCustomersRequest request = new RetrieveCustomersRequest();
        RetrieveCustomersReply customerReply = jmsTemplateAdapter.sendAndReceive("customer", request);
        return customerReply.customers;
    }

    public Set<Position> retrievePortfolio(Customer customer) {
        RetrievePortfolioRequest request = new RetrievePortfolioRequest(customer);
        RetrievePortfolioReply portfolioReply = jmsTemplateAdapter.sendAndReceive("portfolio", request);
        return portfolioReply.portfolio;
    }

    public MoneyAmount retrieveStockPrice(Stock stock) {
        RetrieveStockPriceRequest request = new RetrieveStockPriceRequest(stock);
        RetrieveStockPriceReply stockPriceReply = jmsTemplateAdapter.sendAndReceive("stockPrice", request);
        return stockPriceReply.price;
    }
}
