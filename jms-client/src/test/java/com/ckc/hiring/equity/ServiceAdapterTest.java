package com.ckc.hiring.equity;

import com.ckc.hiring.equity.ServiceAdapter;
import com.ckc.hiring.equity.ServiceCommunicationConfig;
import com.ckc.hiring.equity.pricing.messages.Customer;
import com.ckc.hiring.equity.pricing.messages.MoneyAmount;
import com.ckc.hiring.equity.pricing.messages.Position;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Set;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = { ServiceCommunicationConfig.class })
class ServiceAdapterTest {
    private static final Logger logger = LogManager.getLogger(ServiceAdapterTest.class);

    @Autowired
    ServiceAdapter serviceAdapter;

    @Test
    void apiUsage() {
        Set<Customer> customers = serviceAdapter.retrieveCustomers();

        Customer customer = customers.iterator().next();
        Set<Position> portfolio = serviceAdapter.retrievePortfolio(customer);

        Position position = portfolio.iterator().next();
        MoneyAmount moneyAmount = serviceAdapter.retrieveStockPrice(position.stock);

        logger.info("customer {}, has position {} in his portfolio. The price of a single stock is currently {}.",
                customer, position, moneyAmount);

    }
}
