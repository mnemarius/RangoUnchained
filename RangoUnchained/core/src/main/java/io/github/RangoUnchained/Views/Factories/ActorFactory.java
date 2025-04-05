package io.github.RangoUnchained.Views.Factories;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class ActorFactory {

    public static Actor createActor(ActorType actorType, Stage stage, Runnable function) {
        switch (actorType.getCategory()) {
            case INPUT:
                // Call an InputFactory or handle the creation directly
                return InputFactory.createActor(actorType, stage, function);
            case TABLE:
                // Delegate to your TableFactory
                return TableFactory.createActor(actorType, stage);
            default:
                throw new IllegalArgumentException("Unsupported actor type: " + actorType);
        }
    }
}
