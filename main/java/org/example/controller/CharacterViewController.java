package org.example.controller;

import org.example.view.CharacterView;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CharacterViewController extends MouseAdapter {

    private int MAX_X = 400;
    private int MAX_Y = 450;

    private CharacterView characterView;
    private HeroController heroController;

    public CharacterViewController(CharacterView characterView,  HeroController heroController) {
        this.characterView = characterView;
        this.heroController = heroController;
    }

    @Override
    public void mouseMoved(MouseEvent e){
        boolean mouseEnteredOnCharacterView = isMouseEnteredOnCharacterView(e);

        if (mouseEnteredOnCharacterView) {
            characterView.setBackground(Color.blue);
        } else {
            characterView.setBackground(Color.red);
        }
        characterView.repaint();
    }

    private boolean isMouseEnteredOnCharacterView(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();

        boolean mouseEnteredOnCharacterView = (mouseX < MAX_X) && (mouseY < MAX_Y);
        return mouseEnteredOnCharacterView;
    }

    @Override
    public void mouseClicked(MouseEvent e){
        boolean mouseEnteredOnCharacterView = isMouseEnteredOnCharacterView(e);
        if (mouseEnteredOnCharacterView) {
            heroController.increaseHeroDamage();
        }
    }
}
