package com.stockmarket.domain;

public class Order {
    private final String ticker;
    private final double limitPrice;
    private final int quantity;
    private final TransactionType type;

    public Order(String ticker, double limitPrice, int quantity, TransactionType type) {
        this.ticker = ticker;
        this.limitPrice = limitPrice;
        this.quantity = quantity;
        this.type = type;
    }

    public String getTicker() { return ticker; }
    public double getLimitPrice() { return limitPrice; }
    public int getQuantity() { return quantity; }
    public TransactionType getType() { return type; }
}