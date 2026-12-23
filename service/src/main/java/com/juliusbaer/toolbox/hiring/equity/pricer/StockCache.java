package com.juliusbaer.toolbox.hiring.equity.pricer;

import com.juliusbaer.toolbox.hiring.equity.pricing.messages.Stock;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Component
public class StockCache {
    private final Set<Stock> stocks;

    public StockCache() throws IOException {
        stocks = Collections.unmodifiableSet(parseStocks());
    }

    public Set<Stock> getStocks() {
        return stocks;
    }

    private Set<Stock> parseStocks() throws IOException {
        InputStream is = this.getClass().getResourceAsStream("/Stock.csv");
        Reader reader = new InputStreamReader(is);
        Iterable<CSVRecord> records = CSVFormat.EXCEL.withHeader().parse(reader);
        Set<Stock> stocks = new HashSet<>();
        for (CSVRecord record : records) {
            String symbol = record.get("Ticker");
            String name = record.get("Name");
            String exchange = record.get("Exchange");
            stocks.add(new Stock(symbol, name, exchange));
        }
        return stocks;
    }



}
