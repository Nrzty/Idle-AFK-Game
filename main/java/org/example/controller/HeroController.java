package org.example.controller;

import org.example.model.Hero;

public class HeroController {

    private Hero hero;

    public HeroController(Hero hero) {
        this.hero = hero;
    }

    public void increaseHeroDamage(){
        hero.setDamagePerSecond(hero.getDamagePerSecond() + 1);
    }

    public double getHeroDamage(){
        return hero.getDamage();
    }
}
