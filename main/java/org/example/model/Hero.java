package org.example.model;

import java.util.List;

public class Hero {

    private long damage;
    private double damagePerSecond;

    private List<Upgrade> upgrades;

    public Hero(long damage, double damagePerSecond, List<Upgrade> upgrades) {
        this.damage = damage;
        this.damagePerSecond = damagePerSecond;
        this.upgrades = upgrades;
    }

    public Hero(){

    }

    public long getDamage() {
        return damage;
    }

    public void setDamage(long damage) {
        this.damage = damage;
    }

    public double getDamagePerSecond() {
        return damagePerSecond;
    }

    public void setDamagePerSecond(double damagePerSecond) {
        this.damagePerSecond = damagePerSecond;
    }

    public List<Upgrade> getUpgrades() {
        return upgrades;
    }

    public void setUpgrades(List<Upgrade> upgrades) {
        this.upgrades = upgrades;
    }
}
