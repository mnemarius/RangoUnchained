package io.github.RangoUnchained.Views.Gameplay;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.Box2DDebugRenderer;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.RangoUnchained.Controllers.GameController;
import io.github.RangoUnchained.Controllers.LevelController;
import io.github.RangoUnchained.Model.Components.BodyComponent;
import io.github.RangoUnchained.Model.Components.SpriteComponent;
import io.github.RangoUnchained.Model.Entities.Entity;
import io.github.RangoUnchained.Model.Systems.InputSystem;
import io.github.RangoUnchained.Views.GameOver.GameOverView;
import io.github.RangoUnchained.Views.Menus.PauseMenu;
import io.github.RangoUnchained.Views.Utils.BaseScreen;

public class GamePlayView extends BaseScreen {

    private Touchpad touchpad;
    private LevelController controller;
    private Box2DDebugRenderer box2DDebugRenderer;
    private PauseMenu pauseMenu;

    public GamePlayView(int levelNumber) {
        super(GameController.getInstance());
        
        LevelController.resetInstance();
        controller = LevelController.getInstance();
        controller.initializeSystems(levelNumber);
        pauseMenu = new PauseMenu(game, levelNumber);
        Gdx.app.log("GamePlayView: " + levelNumber, "load");
        box2DDebugRenderer = new Box2DDebugRenderer();
    }

    @Override
    public void show() {
        super.show();

        GamePlayUI.createUI(stage,pauseMenu);
        controller.getSystem(InputSystem.class).setTouchpad(touchpad);
    }

    @Override
    public void render(float delta) {
        try{

        
        // Clear the screen and update camera
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        camera.update();
        viewport.apply();
        
        drawGame();

        if (!pauseMenu.isPaused()) {
            // Update game logic
            controller.step(1 / 60f, 6, 2);
            controller.update(delta);

            
            GamePlayUI.getButtonByName("Pause",stage).setVisible(true);

            // Update and draw the UI stage on top of the game
            stage.act(delta);
            stage.draw();

            if (LevelController.getInstance().isGameOver()) {
                if (LevelController.getInstance().isCompleted()){
                    game.setView(new GameOverView(controller.getLevel().levelNumber,true));
                } else {
                    game.setView(new GameOverView(controller.getLevel().levelNumber,false));
                }
                
            } 
            

        } else {
            // Update and draw the pause menu on top of everything else
            
            pauseMenu.act(delta);
            pauseMenu.draw();
            
            GamePlayUI.getButtonByName("Pause",stage).setVisible(false);
            }
        
        } catch (NullPointerException e) {
            //rendering must complete before the game is over
        }
        
    }


    private void drawGame() {
        batch.begin();

        //controller.getPhysicsSystem().getWorld().step(1/60f, 6, 2);
        for (Entity e : controller.getEntities()) {

            BodyComponent comp = (BodyComponent)e.getComponent(BodyComponent.class);

            float angle = comp==null?0:comp.getBody().getAngle();

            Sprite sprite = ((SpriteComponent) e.getComponent(SpriteComponent.class)).getSprite(angle);
            sprite.setRotation(angle * MathUtils.radiansToDegrees);
            sprite.draw(batch);
        }

        //box2DDebugRenderer.render(controller.getWorld(), camera.combined);
        
        GamePlayUI.updateUI(stage);
        batch.end();
        stage.draw();
    }


    @Override
    public void hide() {
        LevelController.resetInstance();
        controller = null;
        pauseMenu = null;
    }

}
