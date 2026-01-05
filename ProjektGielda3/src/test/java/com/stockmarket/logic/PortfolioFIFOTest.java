package com.stockmarket.logic;

import com.stockmarket.domain.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class PortfolioFIFOTest {

    @Test
    void testFIFO_ScenariuszReferencyjny() {
        // Stan początkowy: 5000 PLN
        Portfolio portfolio = new Portfolio(5000.0);

        // Partia A: 10 sztuk po 100 PLN (2023-01-01)
        // Tworzymy obiekt z ceną 100.0
        Share xyzPrice100 = new Share("XYZ", "XYZ Corp", 100.0, 0);
        portfolio.buyAsset(xyzPrice100, 10, LocalDate.of(2023, 1, 1));

        // Partia B: 10 sztuk po 120 PLN (2023-02-01)
        // KLUCZ: Tworzymy NOWY obiekt z ceną 120.0, aby symulować wzrost ceny na rynku
        Share xyzPrice120 = new Share("XYZ", "XYZ Corp", 120.0, 0);
        portfolio.buyAsset(xyzPrice120, 10, LocalDate.of(2023, 2, 1));

        // Operacja: Sprzedaż 15 sztuk po cenie rynkowej 150 PLN
        // Zysk z Partii A: 10 * (150 - 100) = 500
        // Zysk z Partii B: 5 * (150 - 120) = 150
        // Razem: 650 PLN
        double profit = portfolio.sellAssetFIFO("XYZ", 15, 150.0);

        assertEquals(650.0, profit, 0.001, "Zysk P&L powinien wynosić 650 PLN");
        assertEquals(5, portfolio.getLots("XYZ").get(0).getQuantity(), "W ostatniej partii powinno zostać 5 sztuk");
    }

    @Test
    void testInsufficientFundsException() {
        Portfolio portfolio = new Portfolio(100.0);
        Share share = new Share("AAPL", "Apple", 200.0, 0);

        assertThrows(InsufficientFundsException.class, () -> {
            portfolio.buyAsset(share, 1, LocalDate.now());
        }, "Powinien rzucić wyjątek przy braku środków");
    }
}