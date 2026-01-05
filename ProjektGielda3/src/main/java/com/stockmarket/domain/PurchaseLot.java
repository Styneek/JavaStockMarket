package com.stockmarket.domain;

import java.time.LocalDate;

public class PurchaseLot {
    private final LocalDate purchaseDate;
    private final double unitPrice;
    private int quantity;

    public PurchaseLot(LocalDate purchaseDate, double unitPrice, int quantity) {
        this.purchaseDate = purchaseDate;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public LocalDate getPurchaseDate() { return purchaseDate; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}