package com.stockmarket;

public class Portfolio {
    private static class StockHolding {
        private Stock stock;
        private int quantity;

        public StockHolding(Stock stock, int quantity) {
            this.stock = stock;
            this.quantity = quantity;
        }
    }

    private static final int MAX_HOLDINGS = 10;
    private double cash;
    private StockHolding[] holdings;
    private int holdingsCount;

    public Portfolio(double initialCash) {
        this.cash = initialCash;
        this.holdings = new StockHolding[MAX_HOLDINGS];
        this.holdingsCount = 0;
    }

    public void addStock(Stock stock, int quantity) {
        for (int i = 0; i < holdingsCount; i++) {
            if (holdings[i].stock.equals(stock)) {
                holdings[i].quantity += quantity;
                return;
            }
        }

        if (holdingsCount < MAX_HOLDINGS) {
            StockHolding newHolding = new StockHolding(stock, quantity);
            holdings[holdingsCount] = newHolding;
            holdingsCount++;
        }
    }

    public double calculateStockValue() {
        double totalValue = 0.0;
        for (int i = 0; i < holdingsCount; i++) {
            StockHolding holding = holdings[i];
            totalValue += holding.quantity * holding.stock.getInitialPrice();
        }
        return totalValue;
    }

    public double calculateTotalValue() {
        return cash + calculateStockValue();
    }

    public double getCash() {
        return cash;
    }

    public int getHoldingsCount() {
        return holdingsCount;
    }

    public int getStockQuantity(Stock stock) {
        for (int i = 0; i < holdingsCount; i++) {
            if (holdings[i].stock.equals(stock)) {
                return holdings[i].quantity;
            }
        }
        return 0;
    }
}