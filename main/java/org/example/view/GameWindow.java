package org.example.view;

import org.example.controller.CharacterViewController;
import org.example.controller.HeroController;
import org.example.model.Hero;

import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {

    public GameWindow() {
        super("Game Window");

        Hero hero = new Hero();
        HeroController heroController = new HeroController(hero);

        CharacterView characterView = new CharacterView(hero);

        CharacterViewController characterViewController = new CharacterViewController(characterView, heroController);
        characterView.setController(characterViewController);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        setSize(800, 600);

        add(characterView, BorderLayout.WEST);
        setVisible(true);
    }
}
