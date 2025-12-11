package com.stockmarket.logic;

import com.stockmarket.domain.Asset;
import com.stockmarket.domain.Commodity;
import com.stockmarket.domain.Share;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PortfolioTest {

    @Test
    void BuyAsset_ShouldDecreaseCash_ByCorrectAmount() {
        var portfolio = new Portfolio(1000.0);
        var apple = new Share("AAPL", "Apple", 100.0, 5.0);

        portfolio.buyAsset(apple, 1);
        assertEquals(895.0, portfolio.getCash(), 0.001);
    }

    @Test
    void BuyAsset_ShouldNotChangeCash_WhenFundsAreInsufficient() {
        var portfolio = new Portfolio(50.0); // Za mało kasy
        var expensiveShare = new Share("TSLA", "Tesla", 100.0, 5.0); // Koszt 105

        try {
            portfolio.buyAsset(expensiveShare, 1);
        } catch (InsufficientFundsException e) {
            // Ignorujemy wyjątek, bo sprawdzamy stan konta
        }
        assertEquals(50.0, portfolio.getCash(), 0.001);
    }

    @Test
    void BuyAsset_ShouldAddAssetToHoldings() {
        var portfolio = new Portfolio(1000.0);
        var gold = new Commodity("GLD", "Gold", 100.0, 0.0);

        portfolio.buyAsset(gold, 5);

        assertEquals(5, portfolio.getAssetQuantity(gold));
    }

    @Test
    void BuyAsset_ShouldIncreaseQuantity_WhenAssetAlreadyExists() {
        var portfolio = new Portfolio(1000.0);
        var silver = new Commodity("SLV", "Silver", 20.0, 0.0);

        portfolio.buyAsset(silver, 10); // Pierwszy zakup
        portfolio.buyAsset(silver, 5);  // Dokupienie

        assertEquals(15, portfolio.getAssetQuantity(silver));
    }

    @Test
    void BuyAsset_ShouldThrowException_WhenCashIsInsufficient() {
        var portfolio = new Portfolio(10.0); // Biedny portfel
        var amazon = new Share("AMZN", "Amazon", 100.0, 2.0);

        assertThrows(InsufficientFundsException.class, () -> {
            portfolio.buyAsset(amazon, 1);
        });
    }

    @Test
    void CalculateTotalValue_ShouldIncludeRemainingCash() {
        var portfolio = new Portfolio(500.0);
        assertEquals(500.0, portfolio.calculateTotalPortfolioValue(), 0.001);
    }

    @Test
    void CalculateTotalValue_ShouldSumCashAndAssets_UsingPolymorphism() {
        var portfolio = new Portfolio(2000.0);
        var share = new Share("ABC", "Company", 100.0, 10.0);
        var commodity = new Commodity("OIL", "Oil", 200.0, 0.1);

        portfolio.buyAsset(share, 1);
        portfolio.buyAsset(commodity, 1);

        double totalValue = portfolio.calculateTotalPortfolioValue();

        assertEquals(1970.0, totalValue, 0.001);
    }
}