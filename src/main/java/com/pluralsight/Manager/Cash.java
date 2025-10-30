package com.pluralsight.Manager;

public class Cash extends Asset {
    private int amount;

    public Cash(String description, String dateAcquired, double originalCost, int amount) {
        super(description, dateAcquired, originalCost);
        this.amount = amount;
    }

    @Override
    public double getValue() {
        return 0;
    }
}
