package org.example.view;

import org.example.controller.CharacterViewController;
import org.example.model.Hero;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

public class CharacterView extends JPanel implements PropertyChangeListener {

    private int width = 400;
    private int height = 600;

    private Hero hero;
    private JLabel heroLabel;


    public CharacterView(Hero hero) {
        this.hero = hero;
        this.hero.addPropertyChangeListener(this);
        heroLabel = new JLabel("Damage: " + hero.getDamage());
        setLayout(new BorderLayout());
        setBackground(Color.red);
        setPreferredSize(new Dimension(this.width,this.height));
        add(heroLabel, BorderLayout.NORTH);}

    public void setController(CharacterViewController characterViewController) {
        addMouseListener(characterViewController);
        addMouseMotionListener(characterViewController);
    }

    @Override
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        if ("damage".equals(propertyChangeEvent.getPropertyName())) {
            heroLabel.setText("Damage: " + hero.getDamage());
        }
    }
}
