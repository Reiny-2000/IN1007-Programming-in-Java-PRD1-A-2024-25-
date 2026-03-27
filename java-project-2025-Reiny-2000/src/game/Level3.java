package game;
import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.swing.plaf.ColorUIResource;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Level3  extends GameLevel{
    public Level3(Game game){
        super(game);

        getStudent().setPosition(new Vec2(0,3));
        getStar().setPosition(new Vec2(35,5));

        /* create level specific platforms, enemies,
           pickups, collision listeners, etc.*/


        Shape shape = new BoxShape(4, 2f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, 1f));
        ground.setFillColor(ColorUIResource.white);


        Shape platformShape = new BoxShape(6, 2f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(30, 0f));
        platform1.setFillColor(Color.white);
        platform1.rotateDegrees(-10);


        Shape bridgeShape = new BoxShape(8, 0.2f);
        StaticBody bridger = new StaticBody(this, bridgeShape);
        bridger.setPosition(new Vec2(20f, 16f));
        bridger.setFillColor(Color.black);
        bridger.rotateDegrees(15);


        Shape deathfloorShape = new BoxShape(100,0.5f);
        StaticBody deathfloor = new StaticBody(this, deathfloorShape);
        deathfloor.setFillColor(Color.red);
        deathfloor.setPosition(new Vec2(0,0f));


        Shape ball = new CircleShape(1.5f);

        DynamicBody deathball = new DynamicBody(this,ball);
        deathball.setGravityScale(0.5f);
        deathball.setPosition(new Vec2(11,8.5f));
        deathball.setFillColor(Color.black);
        deathball.setLineColor(Color.red);
        deathball.setGravityScale(1.5f);

        DynamicBody snowball2 = new DynamicBody(this,ball);
        snowball2.setPosition(new Vec2(13,9));
        snowball2.setFillColor(Color.white);
        snowball2.setLineColor(Color.white);

        DynamicBody deathball2 = new  DynamicBody(this,ball);
        deathball2.setGravityScale(0.5f);
        deathball2.setPosition(new Vec2(17,13f));
        deathball2.setFillColor(Color.black);
        deathball2.setLineColor(Color.red);
        deathball2.setGravityScale(1.5f);

        DynamicBody snowball = new DynamicBody(this,ball);
        snowball.setPosition(new Vec2(15,11f));
        snowball.setFillColor(Color.white);
        snowball.setLineColor(Color.white);


        DynamicBody snowball3 = new DynamicBody(this,ball);
        snowball3.setPosition(new Vec2(19,16f));
        snowball3.setFillColor(Color.white);
        snowball3.setLineColor(Color.white);





        CharacterDestruction death = new CharacterDestruction(getStudent());
        deathfloor.addCollisionListener(death);
        deathball.addCollisionListener(death);
        deathball2.addCollisionListener(death);

    }



    public void actionPerformed(ActionEvent ae){

    }
}
