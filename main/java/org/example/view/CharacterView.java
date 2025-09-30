package org.example.view;

import org.example.controller.CharacterViewController;
import org.example.controller.HeroController;
import org.example.model.Hero;

import javax.swing.*;
import java.awt.*;

public class CharacterView extends JPanel {

    private int width = 400;
    private int height = 600;

    private Hero hero;

    public CharacterView(Hero hero) {
        this.hero = hero;
        setLayout(new BorderLayout());
        JLabel heroLabel = new JLabel("Damage: " + hero.getDamage());
        setBackground(Color.red);
        setPreferredSize(new Dimension(this.width,this.height));
        add(heroLabel, BorderLayout.NORTH);}

    public void setController(CharacterViewController characterViewController) {
        addMouseListener(characterViewController);
        addMouseMotionListener(characterViewController);
    }
}
