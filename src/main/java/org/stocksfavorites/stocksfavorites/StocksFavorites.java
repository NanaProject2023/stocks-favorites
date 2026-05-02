package org.stocksfavorites.stocksfavorites;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class StocksFavorites extends Application {

    private static final int MAX_STOCKS = 6;

    private final StockService stockService = new StockService();
    private final FlowPane stockContainer = new FlowPane();
    private final TextField stockInput = new TextField();
    private final Label emptyState = new Label("No stocks added yet.\nEnter a ticker above to build your watchlist.");

    private int stockCount = 0;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");

        VBox topSection = new VBox(10);
        topSection.getStyleClass().add("top-section");
        topSection.setAlignment(Pos.CENTER);

        Label title = new Label("Stocks Favorites");
        title.getStyleClass().add("app-title");

        Label subtitle = new Label("Build your personal stock watchlist");
        subtitle.getStyleClass().add("app-subtitle");

        Label helper = new Label("Track up to 6 stocks. Enter a ticker symbol below to begin.");
        helper.getStyleClass().add("app-helper");

        stockInput.setPromptText("Enter stock ticker (e.g. AAPL)");
        stockInput.getStyleClass().add("stock-input");
        stockInput.setOnAction(e -> addStock());

        Label limitHint = new Label("Up to 6 stocks • Press Enter to add");
        limitHint.getStyleClass().add("limit-hint");

        topSection.getChildren().addAll(title, subtitle, helper, stockInput, limitHint);

        stockContainer.setHgap(20);
        stockContainer.setVgap(20);
        stockContainer.setPadding(new Insets(30));
        stockContainer.setAlignment(Pos.TOP_CENTER);
        stockContainer.getStyleClass().add("stock-container");

        emptyState.getStyleClass().add("empty-state");

        VBox contentWrapper = new VBox(20);
        contentWrapper.setAlignment(Pos.TOP_CENTER);
        contentWrapper.setPadding(new Insets(10, 40, 40, 40));
        contentWrapper.getChildren().addAll(emptyState, stockContainer);

        ScrollPane scrollPane = new ScrollPane(contentWrapper);
        scrollPane.setFitToWidth(true);
        scrollPane.getStyleClass().add("scroll-pane");

        root.setTop(topSection);
        root.setCenter(scrollPane);

        Scene scene = new Scene(root, 1280, 850);
        scene.getStylesheets().add(
                getClass().getResource("/styles.css").toExternalForm()
        );

        stage.setTitle("Stocks Favorites");
        stage.setMinWidth(1000);
        stage.setMinHeight(700);
        stage.setScene(scene);
        stage.show();
    }

    private void addStock() {
        if (stockCount >= MAX_STOCKS) return;

        String ticker = stockInput.getText().trim().toUpperCase();
        if (ticker.isEmpty()) return;

        StockData stockData = stockService.getStockData(ticker);
        StockCard stockCard = new StockCard(stockData);

        stockContainer.getChildren().add(stockCard);
        stockCount++;

        stockInput.clear();

        if (stockCount == 1) {
            emptyState.setVisible(false);
            emptyState.setManaged(false);
        }

        if (stockCount >= MAX_STOCKS) {
            stockInput.setDisable(true);
            stockInput.setPromptText("Maximum of 6 stocks reached");
        }
    }

    public static void main(String[] args) {
        launch();
    }
}