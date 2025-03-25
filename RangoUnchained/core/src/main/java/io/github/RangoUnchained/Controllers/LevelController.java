package io.github.RangoUnchained.Controllers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.World;

import java.util.ArrayList;
import java.util.List;

import io.github.RangoUnchained.Model.Components.BodyComponent;
import io.github.RangoUnchained.Model.Components.SpriteComponent;
import io.github.RangoUnchained.Model.Entities.BallEntity;
import io.github.RangoUnchained.Model.Entities.Entity;
import io.github.RangoUnchained.Model.Entities.PlayerEntity;
import io.github.RangoUnchained.Model.Factories.EntityFactory;
import io.github.RangoUnchained.Model.Systems.AnimationSystem;
import io.github.RangoUnchained.Model.Systems.InputSystem;
import io.github.RangoUnchained.Model.Systems.LifeTimeSystem;
import io.github.RangoUnchained.Model.Systems.MovementSystem;
import io.github.RangoUnchained.Model.Systems.PhysicsSystem;
import io.github.RangoUnchained.Model.Systems.SimpleBodyFactory;
import io.github.RangoUnchained.Views.Utils.Constants;

public class LevelController {

    private static LevelController levelController;
    private List<Entity> entities;
    private World world;
    private MovementSystem movementSystem;
    private PhysicsSystem physicsSystem;
    private InputSystem inputSystem;
    private AnimationSystem animationSystem;
    private LifeTimeSystem lifeTimeSystem;
    private LevelController () {
        entities = new ArrayList<>();
        movementSystem = new MovementSystem();
        world = new World(new Vector2(0f,-10f), true);
        physicsSystem = new PhysicsSystem(world);
        inputSystem = new InputSystem();
        animationSystem = new AnimationSystem();
        lifeTimeSystem = new LifeTimeSystem();
    }

    /* Hvordan skal vi legge til height og width. (Og sette det til spirte og body)
    * Dependencies:
    * - Simple burde bli kalt av Physics
    * - Simple : Height og width (Hvor skal det bli implementert)
    *
    * - Entity : Avhengig
    * */


    public static LevelController getInstance(){
        if (levelController == null) {
            levelController = new LevelController();
        }
        return levelController;
    }

    public List<Entity> getEntities() {
        return entities;
    }
    public void clearSystems() {
        World world = levelController.getWorld();
        for (Entity e : entities) {
            world.destroyBody(((BodyComponent) e.getComponent(BodyComponent.class)).getBody());
            ((SpriteComponent) e.getComponent(SpriteComponent.class)).getTexture().dispose();
        }
        physicsSystem.clearSystems();
        inputSystem.clearSystems();
        movementSystem.clearSystems();
        animationSystem.clearSystems();
        entities.clear();
    }

    public void handleSpawnRequests() {
        for (PhysicsSystem.SpawnRequest request : physicsSystem.getSpawnRequests()) {
            BallEntity newBall = EntityFactory.createBallEntity(
                request.x, request.y, request.radius, request.spritePath, physicsSystem.getWorld(),
            request.timesPopped, request.velocity);

            physicsSystem.addEntity(newBall);
        }
        physicsSystem.clearSpawnRequests();

    }

    public void removeEntities() {
        for (Entity e : physicsSystem.getRemovalQueue()) {
            entities.remove(e);

            Body body = ((BodyComponent) e.getComponent(BodyComponent.class)).getBody();
            if (body != null) {
                world.destroyBody(body);
            }
        }
        physicsSystem.clearRemovalQueue();
    }

    // Skal ta inn JSON etterhvert (tar inn info om hvilke entiteter vi vil ha på hvert level)
    // Initializes systems with entities
    public void initializeSystems() {
        // Use pixel coordinates directly
        PlayerEntity player = EntityFactory.createPlayerEntity(240f, 200f, "Rango/Rango.png", world);
        physicsSystem.addEntity(player);
        inputSystem.addEntity(player);
        animationSystem.addEntity(player);
        movementSystem.addEntity(player);
        entities.add(player);

        BallEntity ball = EntityFactory.createBallEntity(240f, 400f, 10f, "Balls/Big ball.png", world, 0, new Vector2());
        physicsSystem.addEntity(ball);
        entities.add(ball);

        System.out.println("Initialisierte riktig");
    }

    public void initializeWorld() {
        float wallThickness = Constants.pixelsToMeters(30f);
        float worldWidthPixels = 800f;
        float worldHeightPixels = 480f;

        // Right wall (at right edge of screen)
        entities.add(EntityFactory.createObstacleEntity(
            worldWidthPixels - 30f, 0f, 30f, worldHeightPixels,
            "Rango/Tongue.gif", BodyDef.BodyType.StaticBody, world
        ));

        // Roof (at top of screen)
        entities.add(EntityFactory.createObstacleEntity(
            0f, worldHeightPixels - 30f, worldWidthPixels, 30f,
            "Rango/Tongue.gif", BodyDef.BodyType.StaticBody, world
        ));

        // Ground (at bottom of screen)
        entities.add(EntityFactory.createObstacleEntity(
            0f, 0f, worldWidthPixels, 30f,
            "Rango/Tongue.gif", BodyDef.BodyType.StaticBody, world
        ));

        // Left wall (at left edge of screen)
        entities.add(EntityFactory.createObstacleEntity(
            0f, 0f, 30f, worldHeightPixels,
            "Rango/Tongue.gif", BodyDef.BodyType.StaticBody, world
        ));
    }

    public MovementSystem getMovementSystem() {
        return movementSystem;
    }
    public AnimationSystem getAnimationSystem() {
        return animationSystem;
    }

    public PhysicsSystem getPhysicsSystem() {
        return physicsSystem;
    }

    public InputSystem getInputSystem() {
        return inputSystem;
    }

    public World getWorld() {
        return world;
    }

    public LifeTimeSystem getLifeTimeSystem() {
        return lifeTimeSystem;
    }
}
