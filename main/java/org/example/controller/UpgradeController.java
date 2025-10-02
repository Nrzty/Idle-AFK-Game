package org.example.controller;

import org.example.model.Upgrade;
import org.example.service.UpgradeService;

import java.util.List;

public class UpgradeController {

    private List<Upgrade> upgrades;
    private HeroController heroController;

    public UpgradeController(HeroController heroController)
    {
        this.heroController = heroController;
        this.upgrades = loadAllUpgrades();

        for (Upgrade upgrade : upgrades) {
            System.out.println("Upgrade Carregado: " + upgrade.getName());
        }
    }

    public List<Upgrade> loadAllUpgrades(){
        UpgradeService upgradeService = new UpgradeService();
        return upgradeService.loadUpgrades();
    }

    public void purchaseUpgrade(Upgrade upgrade){
        if (this.heroController.getHeroDamage() >= upgrade.getValue()) {
            this.heroController.setHeroDamage((long) (this.heroController.getHeroDamage() - upgrade.getValue()));
            this.heroController.addUpgradeToHero(upgrade);
            upgrade.setLevel(upgrade.getLevel() + 1);
        }
    }
}
