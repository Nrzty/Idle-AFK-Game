package org.example.view;

import org.example.controller.UpgradeController;
import org.example.model.Upgrade;

import java.util.List;

import javax.swing.*;
import java.awt.*;

public class UpgradesView extends JPanel {

    private List<Upgrade> availableUpgrades;
    private UpgradeController upgradeController;

    public UpgradesView(UpgradeController upgradeController) {
        this.availableUpgrades = upgradeController.loadAllUpgrades();
        this.upgradeController = upgradeController;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.GREEN);
        addUpgradeButtons(availableUpgrades);
    }

    public void addUpgradeButtons(List<Upgrade> upgrades) {
        for (Upgrade upgrade : upgrades) {
            JButton upgradeButton = new JButton(
             "<html> "
                     + upgrade.getName()
                     + "<br>"
                     + upgrade.getValue() +
                    "</html>"
            );

            upgradeButton.addActionListener(e -> {
                upgradeController.purchaseUpgrade(upgrade);
            });

            add(upgradeButton);
        }
    }
}
