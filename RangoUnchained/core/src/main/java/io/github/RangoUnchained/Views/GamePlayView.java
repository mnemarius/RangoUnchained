package io.github.RangoUnchained.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

import io.github.RangoUnchained.Controllers.GameController;
import io.github.RangoUnchained.Controllers.LevelController;
import io.github.RangoUnchained.Model.Components.BodyComponent;
import io.github.RangoUnchained.Model.Components.SpriteComponent;
import io.github.RangoUnchained.Model.Entities.BallEntity;
import io.github.RangoUnchained.Model.Entities.Entity;
import io.github.RangoUnchained.Model.Entities.ObstacleEntity;
import io.github.RangoUnchained.Model.Entities.PlayerEntity;
import io.github.RangoUnchained.Model.Factories.EntityFactory;
import io.github.RangoUnchained.Views.Utils.BaseScreen;
import io.github.RangoUnchained.Views.Utils.ButtonFactory;

public class GamePlayView extends BaseScreen {
    private int level;
    private Texture playerTexture;
    private float playerX, playerY;
    private LevelController controller;
    private Box2DDebugRenderer renderer;

//    public GamePlayView(int level) {
//        super(GameController.getInstance());
//        this.level = level;
//    }
    public GamePlayView() {
        super(GameController.getInstance());
        controller = LevelController.getInstance();
        controller.initializeSystems();
        controller.initializeWorld();
        renderer = new Box2DDebugRenderer();
    }

    @Override
    public void show() {
        super.show();

        createUI();
    }

    @Override
    public void render(float delta) {
        // Clear the screen
        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Update camera
        camera.update();

        // Step the physics world
        controller.getWorld().step(1/60f, 6, 2);

        // Handle input and movement
        controller.getInputSystem().handleInputSingleplayer();
        controller.getMovementSystem().updateEntityPosition();

        // Update sprite positions
        controller.getPhysicsSystem().updatePhysics();

        // Render debug lines
        renderer.render(controller.getWorld(), camera.combined);

        // Render sprites
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        for (Entity e : controller.getEntities()) {
            Sprite sprite = ((SpriteComponent) e.getComponent(SpriteComponent.class)).getSprite();
            batch.draw(sprite, sprite.getX(), sprite.getY(), sprite.getWidth(), sprite.getHeight());
        }
        batch.end();
    }

    private void createUI() {
        Table table = new Table();
        table.setFillParent(true);
        table.top().padTop(50);

        // Create Game Over button
        TextButton gameOverButton = ButtonFactory.createButton("End Game", 300, 60, getSkin(), game, () -> game.setView(new GameOverView()));

        table.add(gameOverButton).center();

        stage.addActor(table);
    }

    @Override
    public void hide() {
        super.hide();
        controller.clearSystems();
    }

}
