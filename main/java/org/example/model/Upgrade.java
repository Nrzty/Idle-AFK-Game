package org.example.model;

public class Upgrade {

    private String name;
    private double value;
    private double damagePerSecondsIncrease;
    private int level;

    public Upgrade(String name, double value,  double damagePerSecondsIncrease, int level)
    {
        this.name = name;
        this.value = value;
        this.damagePerSecondsIncrease = damagePerSecondsIncrease;
        this.level = level;
    }

    public Upgrade() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public double getDamagePerSecondsIncrease() {
        return damagePerSecondsIncrease;
    }

    public void setDamagePerSecondsIncrease(double damagePerSecondsIncrease) {
        this.damagePerSecondsIncrease = damagePerSecondsIncrease;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}
