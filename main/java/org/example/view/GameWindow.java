package org.example.view;

import org.example.controller.CharacterViewController;
import org.example.controller.HeroController;
import org.example.controller.UpgradeController;
import org.example.model.Hero;
import org.example.model.Upgrade;

import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {

    public GameWindow() {
        super("Game Window");

        Hero hero = new Hero();
        HeroController heroController = new HeroController(hero);

        Upgrade upgrade = new Upgrade();
        UpgradeController upgradeController = new UpgradeController(heroController);

        CharacterView characterView = new CharacterView(hero);
        StoreView storeView = new StoreView(upgradeController);

        CharacterViewController characterViewController = new CharacterViewController(characterView, heroController);
        characterView.setController(characterViewController);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setSize(800, 600);

        add(characterView, BorderLayout.WEST);
        add(storeView, BorderLayout.EAST);
        setVisible(true);
    }
}
