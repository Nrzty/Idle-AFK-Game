package org.example.controller;

import org.example.model.Hero;
import org.example.model.Upgrade;

public class HeroController {

    private Hero hero;

    public HeroController(Hero hero) {
        this.hero = hero;
    }

    public void increaseHeroDamage(){
        hero.setDamage(hero.getDamage() + 1);
    }

    public double getHeroDamage(){
        return hero.getDamage();
    }

    public void setHeroDamage(long heroDamage){
        this.hero.setDamage(heroDamage);
    }

    public void addUpgradeToHero(Upgrade upgrade){
        this.hero.addHeroUpgrade(upgrade);
    }
}
