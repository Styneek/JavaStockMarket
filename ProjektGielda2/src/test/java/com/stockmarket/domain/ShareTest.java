package com.stockmarket.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShareTest {

    @Test
    void CalculateValue_ShouldIgnoreHandlingFee() {
        double price = 50.0;
        double fee = 10.0; // Opłata manipulacyjna
        var apple = new Share("AAPL", "Apple", price, fee);

        double value = apple.calculateValue(10);
        assertEquals(500.0, value, 0.001);
    }

    @Test
    void CalculatePurchaseCost_ShouldAddHandlingFee() {
        double price = 100.0;
        double fee = 5.0;
        var tesla = new Share("TSLA", "Tesla", price, fee);

        double cost = tesla.calculatePurchaseCost(1);
        assertEquals(105.0, cost, 0.001);
    }

    @Test
    void CalculatePurchaseCost_ShouldAddFeeOnlyOnce_NotPerShare() {
        double price = 10.0;
        double fixedFee = 5.0;
        var pennyStock = new Share("ABC", "Penny Co", price, fixedFee);

        double cost = pennyStock.calculatePurchaseCost(100);
        assertEquals(1005.0, cost, 0.001);
    }

    @Test
    void CalculatePurchaseCost_ShouldApplyFee_EvenIfPriceIsZero() {
        var bankrupt = new Share("BANK", "Bankrupt Co", 0.0, 15.0);
        double cost = bankrupt.calculatePurchaseCost(100);

        assertEquals(15.0, cost, 0.001);
    }
}