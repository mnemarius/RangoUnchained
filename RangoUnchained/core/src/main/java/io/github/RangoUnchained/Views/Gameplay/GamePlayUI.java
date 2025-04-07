package io.github.RangoUnchained.Views.Gameplay;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad;

import io.github.RangoUnchained.Controllers.LevelController;
import io.github.RangoUnchained.Model.Systems.TutorialSystem;
import io.github.RangoUnchained.Views.Factories.ActorFactory;
import io.github.RangoUnchained.Views.Factories.ActorType;
import io.github.RangoUnchained.Views.Menus.PauseMenu;

public class GamePlayUI {
    

    protected static void createUI(Stage stage,PauseMenu pauseMenu) {
        
        stage.addActor((Table)ActorFactory.createActor(ActorType.SHOOTBUTTON, stage,() -> LevelController.getInstance().handleShoot()));
        stage.addActor((Table)ActorFactory.createActor(ActorType.PAUSEBUTTON, stage, () -> pauseMenu.togglePause()));
        stage.addActor((Touchpad)ActorFactory.createActor(ActorType.TOUCHPAD, stage,null));
        Gdx.input.setInputProcessor(stage);
        stage.addActor((Table)ActorFactory.createActor(ActorType.SCORE, stage,null));
        stage.addActor((Table)ActorFactory.createActor(ActorType.TIME, stage,null));
        stage.addActor((Table)ActorFactory.createActor(ActorType.TUTORIAL, stage, null));
    }

    protected static void updateUI(Stage stage){
        try {

            int newScore = LevelController.getInstance().getScore();
            setLabelText("scoreLabel","Score: " + newScore, stage);

            double time = LevelController.getInstance().getLevel().getTimer().getTime();
            setLabelText("timeLabel",String.format("%.1f s", time), stage);
            
            TutorialSystem tutorialSystem = LevelController.getInstance().getSystem(TutorialSystem.class);
            if (tutorialSystem!= null){
                setLabelText("tutorialLabel",tutorialSystem.getTutorialMessage(), stage);
            }
            //updates the actors - disposing of old actors is taken care of inside factory
            stage.addActor((Table)ActorFactory.createActor(ActorType.HEARTS, stage, null));
            stage.addActor((Table)ActorFactory.createActor(ActorType.POWERUP, stage, null));
        
        } catch (NullPointerException e) {
            // Handle the case where the label is not found
            System.out.println("Label not found: " + e.getMessage());
        }
    }

    
    private static void setLabelText(String name, String newText, Stage stage){
        Label label = stage.getRoot().findActor(name);
        if (label != null) {
            label.setText(newText);
        }
    }
    

    private static Table getTableByName(String name, Stage stage) {
        return stage.getRoot().findActor(name);
    }

    protected static Button getButtonByName(String name, Stage stage) {
        Table table = getTableByName(name, stage);
        if (table != null && table.getChildren().size > 0) {
            Actor actor = table.getChildren().first();
            if (actor instanceof Button) {
                return (Button) actor;
            }
        }
        return null;
    }

    

}
