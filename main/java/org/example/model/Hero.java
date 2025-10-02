package org.example.model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.ArrayList;
import java.util.List;

public class Hero {

    private long damage;
    private double damagePerSecond;

    private List<Upgrade> upgrades;

    private final PropertyChangeSupport support = new PropertyChangeSupport(this);

    public Hero(){
        this.upgrades = new ArrayList<>();
    }

    public long getDamage() {
        return damage;
    }

    public void setDamage(long newDamage) {
        long oldDamage = this.damage;
        this.damage = newDamage;

        support.firePropertyChange("damage", oldDamage, newDamage);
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

    public void addHeroUpgrade(Upgrade upgrade){
        this.upgrades.add(upgrade);
    }

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        support.addPropertyChangeListener(pcl);
    }

    public void removePropertyChangeListener(PropertyChangeListener pcl) {
        support.removePropertyChangeListener(pcl);
    }
}
