package io.github.RangoUnchained.Views.Factories;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import io.github.RangoUnchained.Controllers.GameController;
import io.github.RangoUnchained.Controllers.LevelController;
import io.github.RangoUnchained.Model.Components.PowerUpComponent;

public class TableFactory {

    public static Table createActor(ActorType tableType,Stage stage) {
       if (tableType == ActorType.SCORE) {
            return createScoreTable(stage);
        } else if (tableType == ActorType.TIME) {
            return createTimeTable(stage);
        } else if (tableType == ActorType.POWERUP) {
            return createPowerupTable(stage);
        } else if (tableType == ActorType.HEARTS) {
            return createHeartTable(stage);
        } else if (tableType == ActorType.TUTORIAL) {
            return createTutorialTable(stage);
        }
        return null;
    }

    private static Table createTutorialTable(Stage stage) {
        Skin skin = GameController.getSkin();

        // Create a label to display the score
        Label tutorialLabel = new Label("", skin);
        tutorialLabel.setName("tutorialLabel"); // Set a name to easily update it later

        Table tutorialTable = new Table();
        tutorialTable.setFillParent(true); // Let the table span the whole stage
        tutorialTable.center(); // Align to the center of the stage

        tutorialTable.add(tutorialLabel).width(100).height(50); // Set size explicitly
        return tutorialTable;
    }



    private static Table createScoreTable(Stage stage) {
        Skin skin = GameController.getSkin();

        // Create a label to display the score
        Label scoreLabel = new Label("Score: 0", skin);
        scoreLabel.setName("scoreLabel"); // Set a name to easily update it later

        Table scoreTable = new Table();
        scoreTable.setFillParent(true); // Let the table span the whole stage
        scoreTable.top().left().padTop(40).padRight(10); // Adjust padding for proper alignment

        scoreTable.add(scoreLabel);
       return (scoreTable);
    }

    public static Table createTimeTable(Stage stage) {

        Skin skin = GameController.getSkin();

        // Create the label and name it for future updates
        Label timeLabel = new Label("0 s", skin);
        timeLabel.setName("timeLabel");

        // Create a table to position the label at the top-right
        Table timeTable = new Table();
        timeTable.setFillParent(true); // Let the table span the whole stage
        timeTable.right().top().padTop(40); // Align at the top and center with padding

        timeTable.add(timeLabel);

        // Add the table to the stage
       return (timeTable);

    }

    private static Table createPowerupTable(Stage stage) {
        ArrayList<Integer> powerupList = LevelController.getInstance().getPlayerActivePowerup();
        // Remove old hearts
        Actor oldPowerups = stage.getRoot().findActor("powerupContainer");
        if (oldPowerups != null) {
            oldPowerups.remove();
        }

        // New top-left-aligned heart container
        Table powerups = new Table();
        powerups.setName("powerupContainer");
        powerups.top().right().padTop(10).padLeft(42);
        powerups.setFillParent(true);

        float size = 32f;

        for (int powerup : powerupList) {
            Image powerupImage = null;
            if (powerup == PowerUpComponent.SPEED) {
                powerupImage = new Image(new Texture(Gdx.files.internal("Powerup/speed.png")));
                powerups.add(powerupImage).size(size, size).padRight(5);

                } else if (powerup == PowerUpComponent.SHIELD) {
                powerupImage = new Image(new Texture(Gdx.files.internal("Powerup/shield.png")));
                powerups.add(powerupImage).size(size, size).padRight(5);
                } else if (powerup == PowerUpComponent.BALLSIZE) {
                powerupImage = new Image(new Texture(Gdx.files.internal("Powerup/speed.png")));
                powerups.add(powerupImage).size(size, size).padRight(5);
                } else if (powerup == PowerUpComponent.BALLBOUNCE) {
                powerupImage = new Image(new Texture(Gdx.files.internal("Powerup/speed.png")));
                powerups.add(powerupImage).size(size, size).padRight(5);
                }
        }

        return (powerups);
        
    }

    private static Table createHeartTable(Stage stage) {
        // Remove old hearts
        Actor oldHeartContainer = stage.getRoot().findActor("heartContainer");
        if (oldHeartContainer != null) {
            oldHeartContainer.remove();
        }

        // New top-left-aligned heart container
        Table heartTable = new Table();
        heartTable.setName("heartContainer");
        heartTable.top().left().padTop(10).padLeft(10);
        heartTable.setFillParent(true);

        // Load texture (with crisp pixel look)
        Texture heartTexture = new Texture(Gdx.files.internal("UI/heart.png"));
        heartTexture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        float heartSize = 24f;
        int playerHealth = LevelController.getInstance().getPlayerHealth();

        for (int i = 0; i < playerHealth; i++) {
            Image heart = new Image(heartTexture);
            heart.setSize(heartSize, heartSize);

            // Add heart with fixed size, no expand/fill
            heartTable.add(heart).size(heartSize, heartSize).padRight(5);
        }

        return (heartTable);
    }

}
