package com.java.collection;

import java.util.Comparator;

public class MilageComparator implements Comparator<Bikes> {
    @Override
    public int compare(Bikes b1, Bikes b2) {
        return Integer.compare(b1.getMilage(), b2.getMilage());
    }
}
