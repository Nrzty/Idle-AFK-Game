package org.example.model;

public class Upgrade {

    private String name;
    private double value;
    private double damagePerSecondsIncrease;

    public Upgrade(String name, double value,  double cookiesPerSecondsIncrease)
    {
        this.name = name;
        this.value = value;
        this.damagePerSecondsIncrease = cookiesPerSecondsIncrease;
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

    public double getCookiesPerSecondsIncrease() {
        return damagePerSecondsIncrease;
    }

    public void setCookiesPerSecondsIncrease(double cookiesPerSecondsIncrease) {
        this.damagePerSecondsIncrease = cookiesPerSecondsIncrease;
    }
}
