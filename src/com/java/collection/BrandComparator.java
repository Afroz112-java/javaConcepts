package com.java.collection;

import java.util.Comparator;

public class BrandComparator implements Comparator<Bikes> {
    @Override
    public int compare(Bikes b1, Bikes b2) {
        return b1.getBrand().compareTo(b2.getBrand());
    }
}
