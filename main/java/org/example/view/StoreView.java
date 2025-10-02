package org.example.view;

import org.example.controller.HeroController;
import org.example.controller.UpgradeController;

import javax.swing.*;
import java.awt.*;

public class StoreView extends JPanel {

    private int width = 400;
    private int height = 400;

    public StoreView(UpgradeController upgradeController) {
        JLabel jLabel = new JLabel("Store");
        UpgradesView upgradesView = new UpgradesView(upgradeController);
        setLayout(new BorderLayout());
        setBackground(Color.DARK_GRAY);
        setPreferredSize(new Dimension(this.width, this.height));

        add(jLabel, BorderLayout.NORTH);
        add(upgradesView, BorderLayout.CENTER);
    }
}
