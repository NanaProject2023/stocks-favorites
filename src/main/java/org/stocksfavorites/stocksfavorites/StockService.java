package org.stocksfavorites.stocksfavorites;

import java.util.Random;

public class StockService {

    private final Random random = new Random();

    public StockData getStockData(String ticker) {
        double price = 50 + (500 * random.nextDouble());
        double change = -5 + (10 * random.nextDouble());

        return new StockData(
                ticker,
                ticker + " Inc.",
                Math.round(price * 100.0) / 100.0,
                Math.round(change * 100.0) / 100.0
        );
    }
}