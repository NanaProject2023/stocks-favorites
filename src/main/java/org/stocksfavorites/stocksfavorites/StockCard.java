package org.stocksfavorites.stocksfavorites;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class StockCard extends VBox {

    public StockCard(StockData stockData) {
        getStyleClass().add("stock-card");

        setSpacing(10);
        setPadding(new Insets(20));
        setAlignment(Pos.CENTER);
        setPrefWidth(250);
        setPrefHeight(250);

        Label symbolLabel = new Label(stockData.getSymbol());
        symbolLabel.getStyleClass().add("stock-symbol");

        Label companyLabel = new Label(stockData.getCompanyName());
        companyLabel.getStyleClass().add("stock-company");

        Label priceLabel = new Label("$" + stockData.getPrice());
        priceLabel.getStyleClass().add("stock-price");

        Label changeLabel = new Label(stockData.getChangePercent() + "%");
        changeLabel.getStyleClass().add(
                stockData.getChangePercent() >= 0 ? "positive-change" : "negative-change"
        );

        // Create a simple line chart with dummy data
        NumberAxis xAxis = new NumberAxis();
        xAxis.setLabel("Day");

        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Price");

        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setPrefHeight(100);
        lineChart.setLegendVisible(false);
        lineChart.setCreateSymbols(false);

        XYChart.Series<Number, Number> series = new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>(1, stockData.getPrice()));
        series.getData().add(new XYChart.Data<>(2, stockData.getPrice() * 1.02));
        series.getData().add(new XYChart.Data<>(3, stockData.getPrice() * 0.98));
        series.getData().add(new XYChart.Data<>(4, stockData.getPrice() * 1.05));
        series.getData().add(new XYChart.Data<>(5, stockData.getPrice() * 1.01));

        lineChart.getData().add(series);

        getChildren().addAll(symbolLabel, companyLabel, priceLabel, changeLabel, lineChart);
    }
}