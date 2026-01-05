package com.stockmarket.logic;

import com.stockmarket.domain.Order;
import java.util.Comparator;


public class OrderComparator implements Comparator<Order> {
    @Override
    public int compare(Order o1, Order o2) {
        return Double.compare(o2.getLimitPrice(), o1.getLimitPrice());
    }
}