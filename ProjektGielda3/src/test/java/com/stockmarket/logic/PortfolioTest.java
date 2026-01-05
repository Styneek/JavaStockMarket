package com.stockmarket.logic;

import com.stockmarket.domain.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class PortfolioTest {

    @Test
    void SellAsset_ShouldFollowFIFOLogic() {
        // 1. Arrange (Przygotowanie)
        Portfolio portfolio = new Portfolio(3000.0);
        Share xyz = new Share("XYZ", "XYZ Corp", 100.0, 0.0);

        // Kupujemy Partię A: 10 sztuk po 100 PLN
        portfolio.buyAsset(xyz, 10, LocalDate.of(2023, 1, 1));

        // Kupujemy Partię B: 10 sztuk po 120 PLN
        Share xyzPart2 = new Share("XYZ", "XYZ Corp", 120.0, 0.0);
        portfolio.buyAsset(xyzPart2, 10, LocalDate.of(2023, 2, 1));

        // 2. Act (Działanie) - Sprzedajemy 15 sztuk po 150 PLN
        double profit = portfolio.sellAssetFIFO("XYZ", 15, 150.0);

        // 3. Assert (Weryfikacja)
        // Partia A (10 sztuk): 10 * (150-100) = 500
        // Partia B (5 sztuk): 5 * (150-120) = 150
        // Razem zysk: 650
        assertEquals(650.0, profit, 0.001);

        // Sprawdzamy czy w Partii B zostało 5 sztuk
        assertEquals(5, portfolio.getLots("XYZ").get(0).getQuantity());
    }

    @Test
    void BuyAsset_ShouldThrowException_WhenNotEnoughCash() {
        Portfolio portfolio = new Portfolio(50.0);
        Share expensive = new Share("AAPL", "Apple", 100.0, 5.0); // Koszt 105

        assertThrows(InsufficientFundsException.class, () -> {
            portfolio.buyAsset(expensive, 1, LocalDate.now());
        });
    }
}