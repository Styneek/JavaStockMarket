package com.stockmarket.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssetPolymorphismTest {

    @Test
    void testCurrencySpreadPolymorphism() {
        // Przyjmijmy, że Currency dolicza spread do kosztu zakupu
        Currency usd = new Currency("USD", "Dolar", 4.0, 0.10); // Cena 4.0, spread 0.10

        // Koszt zakupu 100 sztuk: 100 * (4.0 + 0.10) = 410
        assertEquals(410.0, usd.calculatePurchaseCost(100), 0.001);
        assertEquals(AssetType.CURRENCY, usd.getType());
    }
}