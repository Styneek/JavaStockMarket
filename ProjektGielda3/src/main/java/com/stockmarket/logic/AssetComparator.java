package com.stockmarket.logic;

import com.stockmarket.domain.Asset;
import java.util.Comparator;

public class AssetComparator implements Comparator<Asset> {
    @Override
    public int compare(Asset a1, Asset a2) {
        // Najpierw sortujemy po Typie
        int typeCompare = a1.getType().compareTo(a2.getType());

        if (typeCompare != 0) {
            return typeCompare;
        }

        // Jeśli typy są takie same, sortujemy po wartości rynkowej
        return Double.compare(a2.getCurrentRate(), a1.getCurrentRate());
    }
}