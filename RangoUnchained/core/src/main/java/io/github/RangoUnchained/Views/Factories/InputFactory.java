package io.github.RangoUnchained.Views.Factories;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Touchpad;

import io.github.RangoUnchained.Controllers.GameController;

public class InputFactory {

    public static Actor createActor(ActorType actorType, Stage stage, Runnable function) {
        
        switch(actorType){
            case SHOOTBUTTON :
                return createShootTable(function);
            
            case PAUSEBUTTON :
                return createPauseTable(function);
            
            case TOUCHPAD :
                return createJoystick();
        }
        return null;
    }

    private static Table createShootTable(Runnable function){
        return createTable(ButtonFactory.createButton("Shoot", 300, 60, GameController.getSkin(), GameController.getInstance(),
        function)).bottom().right().pad(20);
    }

    private static Table createPauseTable(Runnable function){
        return createTable(ButtonFactory.createButton("Pause", 150, 60, GameController.getSkin(), GameController.getInstance(),
        function)).top().padTop(50);
    }

    private static Touchpad createJoystick() {
        Skin skin = GameController.getSkin();
        Texture joystickTexture = new Texture("joyStick.png");
        Image joystickImage = new Image(joystickTexture);

        Touchpad.TouchpadStyle touchpadStyle = new Touchpad.TouchpadStyle();
        touchpadStyle.background = joystickImage.getDrawable();
        touchpadStyle.knob = new Image(skin.getDrawable("default-round")).getDrawable();

        Touchpad touchpad = new Touchpad(10, touchpadStyle);
        touchpad.setBounds(50, 50, 100, 100);
       return touchpad;
    }

    private static Table createTable(Button button) {
        Table table = new Table();
        if (button instanceof TextButton) {
            table.setName(((TextButton) button).getText().toString());
        } else {
            table.setName("UnnamedButton");
        }
        table.setFillParent(true);
        table.add(button);

        return table;
    }
}
