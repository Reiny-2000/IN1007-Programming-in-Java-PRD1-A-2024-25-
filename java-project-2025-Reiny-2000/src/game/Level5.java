package game;
import city.cs.engine.BoxShape;
import city.cs.engine.DynamicBody;
import city.cs.engine.Shape;
import city.cs.engine.StaticBody;
import org.jbox2d.common.Vec2;

import java.awt.*;

public class Level5  extends GameLevel{
    public Level5(Game game){
        super(game);

        getStudent().setPosition(new Vec2(0,100));
        setGravity(0.55f);
        getStar().setPosition(new Vec2(0,-18f));

        /* create level specific platforms, enemies,
           pickups, collision listeners, etc.*/



        Shape bullseye = new BoxShape(1f,0.5f);

        StaticBody sky_plate = new StaticBody(this,bullseye);
        sky_plate.setPosition(new Vec2(0,-20f));
        sky_plate.setFillColor(Color.darkGray);




        Shape cloud = new BoxShape(10f,2f);

        DynamicBody deathcloud = new DynamicBody(this,cloud);
        deathcloud.setPosition(new Vec2(5,85));
        deathcloud.setAngularVelocity(0.5f);
        deathcloud.setFillColor(Color.red);
        deathcloud.setGravityScale(0);

        DynamicBody deathcloud2 = new DynamicBody(this,cloud);
        deathcloud2.setAngularVelocity(1);
        deathcloud2.setPosition(new Vec2(0,20));
        deathcloud2.setFillColor(Color.red);
        deathcloud2.setGravityScale(0);

        DynamicBody deathcloud3 = new DynamicBody(this,cloud);
        deathcloud3.setPosition(new Vec2(-20,30));
        deathcloud3.setAngularVelocity(0.5f);
        deathcloud3.setFillColor(Color.red);
        deathcloud3.setGravityScale(0);


        DynamicBody deathcloud4 = new DynamicBody(this,cloud);
        deathcloud4.setPosition(new Vec2(20,65));
        deathcloud4.setAngularVelocity(1.5f);
        deathcloud4.setFillColor(Color.red);
        deathcloud4.setGravityScale(0);

        StaticBody deathcloud_side = new StaticBody(this,cloud);
        deathcloud_side.setPosition(new Vec2(-25,50f));
        deathcloud_side.setAngleDegrees(20);
        deathcloud_side.setFillColor(Color.red);

        StaticBody deathcloud_side2 = new StaticBody(this,cloud);
        deathcloud_side2.setPosition(new Vec2(30,30f));
        deathcloud_side2.setAngleDegrees(-30);
        deathcloud_side2.setFillColor(Color.red);

        Shape deathfloorShape = new BoxShape(100,0.05f);

        StaticBody deathfloor = new StaticBody(this, deathfloorShape);
        deathfloor.setPosition(new Vec2(0,-35f));
        deathfloor.setFillColor(Color.red);

        CharacterDestruction death = new CharacterDestruction(getStudent());
        deathfloor.addCollisionListener(death);
        deathcloud.addCollisionListener(death);
        deathcloud2.addCollisionListener(death);
        deathcloud3.addCollisionListener(death);
        deathcloud4.addCollisionListener(death);
        deathcloud_side.addCollisionListener(death);
        deathcloud_side2.addCollisionListener(death);
    }

}
