package com.stockmarket.logic;

import com.stockmarket.domain.Asset;
import com.stockmarket.domain.Commodity;
import com.stockmarket.domain.Currency;
import com.stockmarket.domain.Share;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PolymorphismTest {
    private List<Asset> polymorphicAssets;
    private final int QUANTITY = 10;
    private final int SHARE_INDEX = 0;
    private final int COMMODITY_INDEX = 1;
    private final int CURRENCY_INDEX = 2;

    @BeforeEach
    void setUp() {
        double commonBasePrice = 100.0;
        Asset share = new Share("AAPL", "Apple", commonBasePrice, 5.0);
        Asset commodity = new Commodity("GLD", "Gold", commonBasePrice, 0.1);
        Asset currency = new Currency("USD", "Dollar", commonBasePrice, 0.02);

        polymorphicAssets = Arrays.asList(share, commodity, currency);
    }

    @Test
    void CalculateValue_ShareShouldDifferFromCommodity() {
        Asset share = polymorphicAssets.get(SHARE_INDEX);
        Asset commodity = polymorphicAssets.get(COMMODITY_INDEX);

        double shareValue = share.calculateValue(QUANTITY);
        double commodityValue = commodity.calculateValue(QUANTITY);

        assertNotEquals(shareValue, commodityValue,
                "Mimo tej samej ceny startowej, Akcja i Surowiec muszą mieć inną wycenę");
    }

    @Test
    void CalculateValue_ShareShouldDifferFromCurrency() {
        Asset share = polymorphicAssets.get(SHARE_INDEX);
        Asset currency = polymorphicAssets.get(CURRENCY_INDEX);

        double shareValue = share.calculateValue(QUANTITY);
        double currencyValue = currency.calculateValue(QUANTITY);

        assertNotEquals(shareValue, currencyValue,
                "Mimo tej samej ceny startowej, Akcja i Waluta muszą mieć inną wycenę");
    }

    @Test
    void CalculateValue_CommodityShouldDifferFromCurrency() {
        Asset commodity = polymorphicAssets.get(COMMODITY_INDEX);
        Asset currency = polymorphicAssets.get(CURRENCY_INDEX);

        double commodityValue = commodity.calculateValue(QUANTITY);
        double currencyValue = currency.calculateValue(QUANTITY);

        assertNotEquals(commodityValue, currencyValue,
                "Mimo tej samej ceny startowej, Surowiec i Waluta muszą mieć inną wycenę");
    }

    @Test
    void CalculateValue_Share_ShouldBeRawMarketValue() {
        Asset share = polymorphicAssets.get(SHARE_INDEX);
        assertEquals(1000.0, share.calculateValue(QUANTITY), 0.001);
    }

    @Test
    void CalculateValue_Commodity_ShouldIncludeStorageCost() {
        Asset commodity = polymorphicAssets.get(COMMODITY_INDEX);
        assertEquals(900.0, commodity.calculateValue(QUANTITY), 0.001);
    }

    @Test
    void CalculateValue_Currency_ShouldIncludeSpread() {
        Asset currency = polymorphicAssets.get(CURRENCY_INDEX);
        assertEquals(980.0, currency.calculateValue(QUANTITY), 0.001);
    }
}