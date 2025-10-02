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

    private boolean isMouseEnteredOnCharacterView(MouseEvent e) {
        Component sourceComponent = (Component) e.getSource();
        int width = sourceComponent.getWidth();
        int height = sourceComponent.getHeight();

        int mouseX = e.getX();
        int mouseY = e.getY();

        return (mouseX >= 0 && mouseX < width) && (mouseY >= 0 && mouseY < height);
    }

    @Override
    public void mouseClicked(MouseEvent e){
        boolean mouseEnteredOnCharacterView = isMouseEnteredOnCharacterView(e);
        if (mouseEnteredOnCharacterView) {
            heroController.increaseHeroDamage();
        }
    }
}
