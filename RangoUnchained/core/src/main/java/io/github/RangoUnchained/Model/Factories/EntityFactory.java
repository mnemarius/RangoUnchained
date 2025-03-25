package io.github.RangoUnchained.Model.Factories;
import io.github.RangoUnchained.Model.Components.BodyComponent;
import io.github.RangoUnchained.Model.Components.InputComponent;
import io.github.RangoUnchained.Model.Components.LifeTimeComponent;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.FixtureDef;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.badlogic.gdx.physics.box2d.World;

import io.github.RangoUnchained.Model.Components.SpriteComponent;
import io.github.RangoUnchained.Model.Components.StatComponent;
import io.github.RangoUnchained.Model.Entities.BallEntity;
import io.github.RangoUnchained.Model.Entities.ObstacleEntity;
import io.github.RangoUnchained.Model.Entities.PlayerEntity;
import io.github.RangoUnchained.Model.Entities.ProjectileEntity;
import io.github.RangoUnchained.Model.Systems.SimpleBodyFactory;
import io.github.RangoUnchained.Views.Utils.Constants;

public class EntityFactory {

    public static final float PIXELS_TO_METERS = 1 / 64f; // Define this in a constants file

    private EntityFactory() {}

    public static PlayerEntity createPlayerEntity(float x, float y, String spritePath, World world) {
        // Create sprite first to get dimensions
        SpriteComponent spriteComponent = new SpriteComponent(spritePath);

        // Convert screen positions to physics positions
        float physX = Constants.pixelsToMeters(x);
        float physY = Constants.pixelsToMeters(y);

        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(physX, physY);
        bodyDef.fixedRotation = true;

        Body body = world.createBody(bodyDef);
        BodyComponent bodyComponent = new BodyComponent(bodyDef);
        bodyComponent.setBody(body);

        // Calculate width and height in meters
        float width = Constants.pixelsToMeters(spriteComponent.getSprite().getWidth());
        float height = Constants.pixelsToMeters(spriteComponent.getSprite().getHeight());

        InputComponent inputComponent = new InputComponent();

        PlayerEntity player = new PlayerEntity(bodyComponent, spriteComponent, inputComponent);
        body.setUserData(player);

        PolygonShape shape = new PolygonShape();
        shape.setAsBox(width/2, height/2);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.density = 1.0f;
        fixtureDef.friction = 0.4f;
        body.createFixture(fixtureDef);
        shape.dispose();

        return player;
    }


    public static BallEntity createBallEntity(float x, float y, float radius, String spritePath, World world, int timesPopped, Vector2 initialVelocity) {
        // Convert initial position to meters
        float physX = Constants.pixelsToMeters(x);
        float physY = Constants.pixelsToMeters(y);
        float physRadius = Constants.pixelsToMeters(radius);

        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.DynamicBody;
        bodyDef.position.set(physX, physY);
        BodyComponent bodyComponent = new BodyComponent(bodyDef);

        StatComponent statComponent = new StatComponent();
        statComponent.setTimesPopped(timesPopped);

        SpriteComponent spriteComponent = new SpriteComponent(spritePath);
        // Set sprite position in pixels
        spriteComponent.getSprite().setPosition(x, y);

        BallEntity ball = new BallEntity(bodyComponent, statComponent, spriteComponent);

        FixtureDef fixtureDef = new FixtureDef();
        Body body = world.createBody(bodyComponent.getBodyDef());
        body.setLinearVelocity(initialVelocity);
        bodyComponent.setBody(body);
        body.setUserData(ball);

        CircleShape circleShape = new CircleShape();
        circleShape.setRadius(physRadius);
        fixtureDef.shape = circleShape;
        fixtureDef.density = 1f;
        fixtureDef.friction = 0.4f;
        fixtureDef.restitution = 1;
        body.createFixture(fixtureDef);
        circleShape.dispose();

        return ball;
    }

    public static ObstacleEntity createObstacleEntity(float x, float y, float width, float height, String spritePath, BodyDef.BodyType bodyType, World world) {
        // Convert to meters for physics body
        float physX = Constants.pixelsToMeters(x);
        float physY = Constants.pixelsToMeters(y);
        float physWidth = Constants.pixelsToMeters(width);
        float physHeight = Constants.pixelsToMeters(height);

        BodyDef bodyDef = new BodyDef();
        bodyDef.type = bodyType;
        // Center the body at the given coordinates in meters
        bodyDef.position.set(physX + physWidth/2, physY + physHeight/2);

        Body body = world.createBody(bodyDef);
        BodyComponent bodyComponent = new BodyComponent(bodyDef);
        bodyComponent.setBody(body);

        PolygonShape shape = new PolygonShape();
        shape.setAsBox(Math.abs(physWidth/2), Math.abs(physHeight/2));

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.friction = 0.4f;

        body.createFixture(fixtureDef);
        shape.dispose();

        SpriteComponent spriteComponent = new SpriteComponent(spritePath);

        // Set sprite size and position in pixels
        spriteComponent.getSprite().setSize(width, height);
        spriteComponent.getSprite().setPosition(x, y);

        ObstacleEntity obstacleEntity = new ObstacleEntity(bodyComponent, spriteComponent);
        body.setUserData(obstacleEntity);

        return obstacleEntity;
    }


    public static ProjectileEntity createProjectileEntity(float x, float y, String spritePath, World world) {
        // Convert screen coordinates to physics (meter) coordinates
        float physX = Constants.pixelsToMeters(x);
        float physY = Constants.pixelsToMeters(y);

        BodyDef bodyDef = new BodyDef();
        bodyDef.type = BodyDef.BodyType.KinematicBody;
        bodyDef.position.set(physX, physY + 32);

        BodyComponent bodyComponent = new BodyComponent(bodyDef);
        Body body = world.createBody(bodyComponent.getBodyDef());
        bodyComponent.setBody(body);

        SpriteComponent spriteComponent = new SpriteComponent(spritePath);
        float spriteWidth = spriteComponent.getSprite().getWidth();
        float spriteHeight = spriteComponent.getSprite().getHeight();

        float scaledWidth = spriteWidth * 5;
        float scaledHeight = spriteHeight * 5;
        System.out.println("sprite - w: " + scaledWidth + " : h: " + scaledHeight);
        // Set sprite size
        spriteComponent.getSprite().setSize(scaledWidth, scaledHeight);

        // Set sprite position in pixels, centered on the body
        spriteComponent.getSprite().setPosition(
            x - scaledWidth / 2,
            (y - scaledHeight / 2) + 32
        );

        // Convert scaled dimensions to meters for physics shape
        float physWidth = Constants.pixelsToMeters(scaledWidth);
        float physHeight = Constants.pixelsToMeters(scaledHeight);

        PolygonShape shape = new PolygonShape();
        shape.setAsBox(physWidth / 2, physHeight / 2);

        FixtureDef fixtureDef = new FixtureDef();
        fixtureDef.shape = shape;
        fixtureDef.friction = 0.4f;

        body.createFixture(fixtureDef);
        shape.dispose();

        // Attach sprite to entity
        ProjectileEntity projectileEntity = new ProjectileEntity(bodyComponent, spriteComponent, new LifeTimeComponent(45));
        body.setUserData(projectileEntity);

        return projectileEntity;
    }



    // Flere public entity-metoder på samme format. Følg logical view
}
