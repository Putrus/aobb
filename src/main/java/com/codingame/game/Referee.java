package com.codingame.game;
import java.util.List;
import java.util.Random;

import com.codingame.gameengine.core.AbstractPlayer.TimeoutException;
import com.codingame.gameengine.core.AbstractReferee;
import com.codingame.gameengine.core.MultiplayerGameManager;
import com.codingame.gameengine.module.entities.GraphicEntityModule;
import com.codingame.gameengine.module.entities.ScaleMode;
import com.codingame.gameengine.module.entities.Sprite;
import com.codingame.gameengine.module.toggle.ToggleModule;
import com.codingame.gameengine.module.tooltip.TooltipModule;
import com.google.inject.Inject;

public class Referee extends AbstractReferee {
    // Uncomment the line below and comment the line under it to create a Solo Game
    // @Inject private SoloGameManager<Player> gameManager;
    @Inject private MultiplayerGameManager<Player> gameManager;
    @Inject private GraphicEntityModule graphicEntityModule;
    @Inject private ToggleModule toggleModule;
    @Inject private TooltipModule tooltipModule;

    private Random random;

    @Override
    public void init() {
        random = new Random(gameManager.getSeed());

        for (int i = 0; i < gameManager.getPlayerCount(); ++i) {
            gameManager.getPlayer(i).sendInputLine("Init");
        }
        drawBackground();
        // to add tooltip for image
        //tooltipModule.setTooltipText(background, "tip");
    }

    @Override
    public void gameTurn(int turn) {
        addPhaseTooltip(turn);
        Phase phase = getPhase(turn);
        switch (phase) {
            case HERO_HIRING:
            case CREATURE_RECRUITMENT:

                break;
            case COMBAT:
        }

        for (Player player : gameManager.getActivePlayers()) {
            player.sendInputLine("input");
            player.execute();
        }

        for (Player player : gameManager.getActivePlayers()) {
            try {
                List<String> outputs = player.getOutputs();
                // Check validity of the player output and compute the new game state
            } catch (TimeoutException e) {
                player.deactivate(String.format("$%d timeout!", player.getIndex()));
            }
        }        
    }

    private void drawBackground() {
        graphicEntityModule.createSprite()
                .setImage("backgrounds/colosseum.png")
                .setScaleMode(ScaleMode.NEAREST)
                .setScale(2.0);

        // Thin grid: active only when toggle 'gridThin' is true
        Sprite thinGrid = graphicEntityModule.createSprite()
                .setImage("grid/thin.png")
                .setScaleMode(ScaleMode.NEAREST)
                .setScale(2.0);
        toggleModule.displayOnToggleState(thinGrid, "gridThin", true);

        // Thick grid: active only when toggle 'gridThick' is true
        Sprite thickGrid = graphicEntityModule.createSprite()
                .setImage("grid/thick.png")
                .setScaleMode(ScaleMode.NEAREST)
                .setScale(2.0);
        toggleModule.displayOnToggleState(thickGrid, "gridThick", true);
    }

    private void addPhaseTooltip(int turn) {
        for (Phase phase : Phase.values()) {
            if (phase.isStartingAt(turn)) {
                gameManager.addTooltip(gameManager.getPlayer(0), phase.getDisplayName());
            }
        }
    }

    private Phase getPhase(int turn) {
        return Phase.fromTurn(turn);
    }

    private void sendInputs(Player player) {

    }
}
