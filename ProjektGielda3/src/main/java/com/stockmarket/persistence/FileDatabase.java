package com.stockmarket.persistence;

import com.stockmarket.domain.Asset;
import com.stockmarket.domain.PurchaseLot;
import com.stockmarket.domain.Share;
import com.stockmarket.logic.DataIntegrityException;
import com.stockmarket.logic.Portfolio;
import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class FileDatabase {

    public void save(Portfolio portfolio, String path) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path))) {
            writer.write("HEADER|CASH|" + portfolio.getCash());
            writer.newLine();

            for (Map.Entry<String, List<PurchaseLot>> entry : portfolio.getHoldings().entrySet()) {
                String ticker = entry.getKey();
                List<PurchaseLot> lots = entry.getValue();

                int totalQty = 0;
                for (PurchaseLot lot : lots) {
                    totalQty += lot.getQuantity();
                }

                writer.write("ASSET|SHARE|" + ticker + "|" + totalQty);
                writer.newLine();

                for (PurchaseLot lot : lots) {
                    writer.write("LOT|" + lot.getPurchaseDate() + "|" + lot.getQuantity() + "|" + lot.getUnitPrice());
                    writer.newLine();
                }
            }
        }
    }

    public Portfolio load(String path) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line = reader.readLine();
            if (line == null || !line.startsWith("HEADER")) {
                throw new DataIntegrityException("Błędny format nagłówka pliku.");
            }

            String[] headerParts = line.split("\\|");
            double cash = Double.parseDouble(headerParts[2]);
            Portfolio portfolio = new Portfolio(cash);

            String currentTicker = null;
            int expectedQty = 0;
            int actualQty = 0;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");

                if (parts[0].equals("ASSET")) {
                    validateIntegrity(currentTicker, expectedQty, actualQty);

                    currentTicker = parts[2];
                    expectedQty = Integer.parseInt(parts[3]);
                    actualQty = 0;
                } else if (parts[0].equals("LOT")) {
                    if (currentTicker == null) {
                        throw new DataIntegrityException("Napotkano linię LOT przed zdefiniowaniem ASSET.");
                    }

                    LocalDate date = LocalDate.parse(parts[1]);
                    int qty = Integer.parseInt(parts[2]);
                    double price = Double.parseDouble(parts[3]);

                    actualQty += qty;
                    addLotToPortfolio(portfolio, currentTicker, new PurchaseLot(date, price, qty));
                }
            }
            validateIntegrity(currentTicker, expectedQty, actualQty);

            return portfolio;
        }
    }

    private void addLotToPortfolio(Portfolio portfolio, String ticker, PurchaseLot lot) {
        if (!portfolio.getHoldings().containsKey(ticker)) {
            portfolio.getHoldings().put(ticker, new ArrayList<PurchaseLot>());
        }
        portfolio.getHoldings().get(ticker).add(lot);
    }

    private void validateIntegrity(String ticker, int expected, int actual) {
        if (ticker != null && expected != actual) {
            throw new DataIntegrityException("Niespójność danych dla aktywa: " + ticker
                    + ". Zadeklarowano: " + expected + ", w partiach znaleziono: " + actual);
        }
    }
}