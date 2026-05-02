package org.stocksfavorites.stocksfavorites;

public class StockData {

    private final String symbol;
    private final String companyName;
    private final double price;
    private final double changePercent;

    public StockData(String symbol, String companyName, double price, double changePercent) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
        this.changePercent = changePercent;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    public double getChangePercent() {
        return changePercent;
    }
}