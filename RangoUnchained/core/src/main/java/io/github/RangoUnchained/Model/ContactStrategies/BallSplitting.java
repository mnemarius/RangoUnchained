package io.github.RangoUnchained.Model.ContactStrategies;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;

import io.github.RangoUnchained.Controllers.LevelController;
import io.github.RangoUnchained.Model.Components.BallComponent;
import io.github.RangoUnchained.Model.Components.SpriteComponent;
import io.github.RangoUnchained.Model.Components.StatComponent;
import io.github.RangoUnchained.Model.Entities.BallEntity;
import io.github.RangoUnchained.Model.Entities.ProjectileEntity;
import io.github.RangoUnchained.Model.Systems.ContactSystem;
import io.github.RangoUnchained.Model.Systems.ContactSystem.CollisionEvent;
import io.github.RangoUnchained.Model.Systems.TutorialSystem;
import io.github.RangoUnchained.Model.level.GameLevel.LevelData.EntityData;
import io.github.RangoUnchained.Model.level.GameLevel.LevelData.EntityData.Position;
import io.github.RangoUnchained.Model.level.GameLevel.LevelData.EntityData.Type;

public class BallSplitting implements ContactStrategy{

    @Override
    public void setContactStrategies() {
        ContactSystem centralContactListener = LevelController.getInstance().getSystem(ContactSystem.class);
        centralContactListener.subscribe(
        BallEntity.class, ProjectileEntity.class,
        this::ProjectileBallContact, // For beginContact
        null);
    }

    public void ProjectileBallContact(CollisionEvent collisionEvent){

       

        Gdx.app.log("Projectile","fjfj");

        BallEntity ball;

        if (collisionEvent.entityA instanceof BallEntity) {
            ball = (BallEntity) collisionEvent.entityA;;
        } else {
            ball = (BallEntity) collisionEvent.entityB;
        }

        SpriteComponent spriteComponent = (SpriteComponent) ball.getComponent(SpriteComponent.class);


        StatComponent statComponent = (StatComponent) ball.getComponent(StatComponent.class);
        

        float xPos = spriteComponent.getSprite().getX();
        float yPos = spriteComponent.getSprite().getY()+50;
        int timesPopped = statComponent.getTimesPopped();
       

        LevelController.getInstance().handleRemovalRequests(ball);
        LevelController.getInstance().getSystem(TutorialSystem.class).flagBallKilled();
        BallComponent ballcomp = (BallComponent) ball.getComponent(BallComponent.class);
        

        String spawnName = "Ball " + ballcomp.getTypeName();

        int size = timesPopped == 0 ? 2:timesPopped == 1 ? 1:0;
        Vector2 newVelocity = new Vector2((0), (5));


        if (size == 0){
            return;
        }

        EntityData dataRight = new EntityData();
        dataRight.position = new Position();
        dataRight.position.x = xPos +50;
        dataRight.position.y = yPos;
        dataRight.type = new Type();
        dataRight.type.type = "ball";
        dataRight.type.subType = ballcomp.getTypeName();
        dataRight.type.size = size;
        newVelocity.x = 2;
        dataRight.velocity = newVelocity;
        dataRight.name = spawnName;

        
        EntityData dataLeft = new EntityData();
        dataLeft.position = new Position();
        dataLeft.position.x = xPos -20;
        dataLeft.position.y = yPos;
        dataLeft.type = new Type();
        dataLeft.type.type = "ball";
        dataLeft.type.subType = ballcomp.getTypeName();
        dataLeft.type.size = size;
        newVelocity.x = -2;
        dataLeft.velocity = newVelocity;
        dataLeft.name = spawnName;

        LevelController.getInstance().handleSpawnRequests(dataLeft);
        LevelController.getInstance().handleSpawnRequests(dataRight);
    
    }
    
}
