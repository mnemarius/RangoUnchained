package io.github.RangoUnchained.Model.Systems;

import java.util.Arrays;

import com.badlogic.gdx.math.Vector2;

import io.github.RangoUnchained.Model.Components.InputComponent;
import io.github.RangoUnchained.Model.Components.TutorialComponent;
import io.github.RangoUnchained.Model.Entities.Entity;
import io.github.RangoUnchained.Model.Tutorial.KillCountStep;
import io.github.RangoUnchained.Model.Tutorial.SpawnEntityStep;
import io.github.RangoUnchained.Model.Tutorial.LevelCountDown;
import io.github.RangoUnchained.Model.Tutorial.MoveLeftStrategy;
import io.github.RangoUnchained.Model.Tutorial.MoveRightStrategy;
import io.github.RangoUnchained.Model.Tutorial.NoteStrategy;
import io.github.RangoUnchained.Model.Tutorial.ShootStrategy;
import io.github.RangoUnchained.Model.Tutorial.TutorialManager;
import io.github.RangoUnchained.Model.level.GameLevel.LevelData.EntityData;
import io.github.RangoUnchained.Model.level.GameLevel.LevelData.EntityData.Position;
import io.github.RangoUnchained.Model.level.GameLevel.LevelData.EntityData.Type;

/**
 * ECS system responsible for updating the tutorial.
 * It leverages the TutorialManager to drive tutorial progression via the Strategy Pattern.
 */
public class TutorialSystem implements System {

    private final ComponentFilter filter = new ComponentFilter();
    private final TutorialManager tutorialManager;

    /**
     * Constructs the TutorialSystem and initializes the TutorialManager with the tutorial steps.
     */
    public TutorialSystem(){
        // Require both TutorialComponent and InputComponent for entities processed by this system.
        filter.require(TutorialComponent.class);
        filter.require(InputComponent.class);

        EntityData data = new EntityData();
        data.position = new Position();
        data.position.x = 300;
        data.position.y = 300;
        data.type = new Type();
        data.type.type = "ball";
        data.type.subType = "TumbleWeed";
        data.type.size = 2;
        data.velocity = new Vector2(2,2);

        EntityData data2 = new EntityData();
        data2.position = new Position();
        data2.position.x = 300;
        data2.position.y = 300;
        data2.type = new Type();
        data2.type.type = "ball";
        data2.type.subType = "Armedillo";
        data2.type.size = 2;
        data2.velocity = new Vector2(2,2);

        EntityData data3 = new EntityData();
        data3.position = new Position();
        data3.position.x = 300;
        data3.position.y = 300;
        data3.name = "SpeedPowerUp";
        data3.type = new Type();
        data3.type.type = "powerup";
        data3.type.subType = "speed";
        data3.type.size = 2;
        data3.velocity = new Vector2(2,2);

        // Initialize the TutorialManager with a sequence of tutorial strategies.
        tutorialManager = new TutorialManager(Arrays.asList(
            new MoveLeftStrategy(),
            new MoveRightStrategy(),
            new ShootStrategy(),


           

            new SpawnEntityStep(data,1, "shoot the armedillo to split it",15),
            new KillCountStep(2, 15,"when the armedillo splits, shoot the small balls"),
            new NoteStrategy(2,"if enemies hit you, you lose a heart"),
            new SpawnEntityStep(data2,2, "there are different types of enemies",15),
            new NoteStrategy(5,"smaller enemies bounce lower!"),
            new SpawnEntityStep(data3,100, "pick up the speed powerup to move faster and avoid enemies", 7),
            new NoteStrategy(2,"active powerups are shown on the top right"),
            new NoteStrategy(2,"if you lose all hearts, its game over"),
            new LevelCountDown()
        ));
    }

    /**
     * Updates the tutorial logic for a given entity.
     *
     * @param entity    the entity containing the TutorialComponent and InputComponent
     */
    public void updateEntity(Entity entity, float delta) {
        TutorialComponent tutorial = (TutorialComponent)entity.getComponent(TutorialComponent.class);
        InputComponent input = (InputComponent)entity.getComponent(InputComponent.class);

        updateContext(input);
        // get the current context of a step.


        // Delegate the update to the TutorialManager.
        tutorialManager.update((delta));

        // Update the TutorialComponent's message for display.
        tutorial.message = tutorialManager.getCurrentMessage();
    }

    @Override
    public boolean filter(Entity entity) {
        return filter.matches(entity);
    }

    private void updateContext(InputComponent input){
        tutorialManager.getCurrentContext().shoot = input.isShoot()|| tutorialManager.getCurrentContext().shoot;
        tutorialManager.getCurrentContext().left = input.isLeft()|| tutorialManager.getCurrentContext().left;
        tutorialManager.getCurrentContext().right = input.isRight()|| tutorialManager.getCurrentContext().right;
    }

    public void flagBallKilled() {
        tutorialManager.getCurrentContext().amountBallsKilled ++;
    }

    public String getTutorialMessage(){
        return tutorialManager.getCurrentMessage();
    }

    public void flagPlayerHit() {
        tutorialManager.getCurrentContext().takenDamage = true;
    }
}
