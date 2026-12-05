package model;

import unit.Unit;

public class Measurement {
    private final double amount;
    private final Unit unit;

    public Measurement(double amount, Unit unit) {
        this.amount = amount;
        this.unit = unit;
    }

    public Measurement(Measurement toCopy) {
        this.amount = toCopy.getAmount();
        this.unit = toCopy.getUnit();
    }

    public double getAmount() {
        return amount;
    }

    public Unit getUnit() {
        return unit;
    }
}
