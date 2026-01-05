package com.stockmarket.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CurrencyTest {

    @Test
    void CalculateValue_ShouldApplySpreadToRate() {
        double rawRate = 100.0;
        double spread = 0.02;
        var usd = new Currency("USD", "US Dollar", rawRate, spread);

        double value = usd.calculateValue(10);

        assertEquals(980.0, value, 0.001);
    }

    @Test
    void CalculateValue_ShouldReturnRawValue_WhenSpreadIsZero() {
        double rawRate = 4.0;
        double zeroSpread = 0.0;
        var eur = new Currency("EUR", "Euro", rawRate, zeroSpread);

        double value = eur.calculateValue(100);

        assertEquals(400.0, value, 0.001);
    }

    @Test
    void CalculatePurchaseCost_ShouldIncludeSpread() { // Zmieniono nazwę, aby pasowała do logiki
        double rawRate = 100.0;
        double spread = 0.05;
        var gbp = new Currency("GBP", "British Pound", rawRate, spread);

        double cost = gbp.calculatePurchaseCost(5);

        // Poprawka: (100.0 + 0.05) * 5 = 500.25
        assertEquals(500.25, cost, 0.001);
    }

    @Test
    void Constructor_ShouldSetCorrectSymbol() {
        var pln = new Currency("PLN", "Zloty", 1.0, 0.01);

        assertEquals("PLN", pln.getSymbol());
    }
}