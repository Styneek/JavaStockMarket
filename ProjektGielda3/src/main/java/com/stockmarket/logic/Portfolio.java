package com.stockmarket.logic;

import com.stockmarket.domain.*;
import java.time.LocalDate;
import java.util.*;

public class Portfolio {
    private double cash;
    private final Map<String, List<PurchaseLot>> holdings;
    private final Set<String> watchlist;
    private final PriorityQueue<Order> orderBook;

    public Portfolio(double initialCash) {
        this.cash = initialCash;
        this.holdings = new HashMap<>();
        this.watchlist = new HashSet<>();
        this.orderBook = new PriorityQueue<>(11, new OrderComparator());
    }

    public void addToWatchlist(String ticker) {
        watchlist.add(ticker);
    }

    public void addOrder(Order order) {
        orderBook.add(order);
    }

    public void buyAsset(Asset asset, int quantity, LocalDate date) {
        double cost = asset.calculatePurchaseCost(quantity);
        if (cash < cost) {
            throw new InsufficientFundsException("Brak środków na zakup: " + asset.getSymbol());
        }

        cash -= cost;
        String ticker = asset.getSymbol();

        if (!holdings.containsKey(ticker)) {
            holdings.put(ticker, new ArrayList<PurchaseLot>());
        }

        holdings.get(ticker).add(new PurchaseLot(date, asset.getCurrentRate(), quantity));
    }

    public double sellAssetFIFO(String ticker, int quantityToSell, double currentMarketPrice) {
        if (!holdings.containsKey(ticker)) {
            throw new IllegalArgumentException("Nie posiadasz aktywa: " + ticker);
        }

        List<PurchaseLot> lots = holdings.get(ticker);
        double totalPL = 0;
        int remaining = quantityToSell;

        Iterator<PurchaseLot> it = lots.iterator();
        while (it.hasNext() && remaining > 0) {
            PurchaseLot lot = it.next();
            int sellFromThisLot = Math.min(lot.getQuantity(), remaining);

            totalPL += sellFromThisLot * (currentMarketPrice - lot.getUnitPrice());

            lot.setQuantity(lot.getQuantity() - sellFromThisLot);
            remaining -= sellFromThisLot;

            if (lot.getQuantity() == 0) {
                it.remove();
            }
        }

        if (remaining > 0) {
            throw new IllegalStateException("Niewystarczająca liczba sztuk do sprzedaży!");
        }

        this.cash += quantityToSell * currentMarketPrice;
        return totalPL;
    }

    public double getCash() { return cash; }
    public Map<String, List<PurchaseLot>> getHoldings() { return holdings; }
    public PriorityQueue<Order> getOrderBook() { return orderBook; }

    public List<PurchaseLot> getLots(String ticker) {
        return holdings.getOrDefault(ticker, new ArrayList<PurchaseLot>());
    }

    public List<Asset> getSortedAssets(Map<String, Asset> marketAssets) {
        List<Asset> sortedList = new ArrayList<>();

        for (String ticker : holdings.keySet()) {
            Asset asset = marketAssets.get(ticker);
            if (asset != null) {
                sortedList.add(asset);
            }
        }
        Collections.sort(sortedList, new AssetComparator());

        return sortedList;
    }
}