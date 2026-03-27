package game;
import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;
import javax.swing.*;
import javax.swing.plaf.ColorUIResource;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Level1 extends GameLevel{
    public Level1(Game game){
        //base class will create the player & new level entry.
        super(game);

        getStudent().setPosition(new Vec2(0,0));
        getStar().setPosition(new Vec2(0,10));

        /* create level specific platforms, enemies,
           pickups, collision listeners, etc.*/



        //the student object is now linked
        //to a field rather than a variable
        // student = new Student(this);
        //  star = new Star(this);


        // make the ground
        Shape shape = new BoxShape(16, 0.5f);
        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -11.5f));
        ground.setFillColor(ColorUIResource.white);

        // make NPCs


        //**move** here the rest of the code from Game.java that
        //populates the World - add platforms, Student, etc.
        //(don't add anything related to the view)
        //2. populate it with bodies (ex: platforms, collectibles, characters)

        // make suspended platforms
        Shape platformShape = new BoxShape(3, 0.5f);
        StaticBody platform1 = new StaticBody(this, platformShape);
        platform1.setPosition(new Vec2(-8, -4f));
        platform1.setFillColor(Color.gray);
        platform1.rotateDegrees(-10);

        Shape platformShape2 = new BoxShape(4, 0.5f);
        StaticBody platform2 = new StaticBody(this, platformShape2);
        platform2.setPosition(new Vec2(8, -4f));
        platform2.rotateDegrees(14);
        platform2.setFillColor(Color.gray);

        Shape platformShape3 = new BoxShape(4, 0.75f);
        StaticBody platform3 = new StaticBody(this, platformShape3);
        platform3.setPosition(new Vec2(0, +4f));
        platform3.rotate(15);
        platform3.setFillColor(Color.gray);

        Shape ball = new CircleShape(1.5f);
        DynamicBody deathball = new DynamicBody(this,ball);
        deathball.setGravityScale(0.5f);
        deathball.setPosition(new Vec2(2,8f));
        deathball.setFillColor(Color.black);
        deathball.setLineColor(Color.red);
        deathball.setGravityScale(1.5f);
        DynamicBody deathball2 = new  DynamicBody(this,ball);
        deathball2.setGravityScale(0.5f);
        deathball2.setPosition(new Vec2(-5,8f));
        deathball2.setFillColor(Color.black);
        deathball2.setLineColor(Color.red);
        deathball2.setGravityScale(1.5f);

        Shape deathfloorShape = new BoxShape(100,0.05f);
        StaticBody deathfloor = new StaticBody(this, deathfloorShape);
        deathfloor.setFillColor(Color.red);
        deathfloor.setPosition(new Vec2(0,-30f));


        CharacterDestruction death = new CharacterDestruction(getStudent());
        deathball.addCollisionListener(death);
        deathball2.addCollisionListener(death);
        deathfloor.addCollisionListener(death);


        getStar().setPosition(new Vec2(-2,8.5f));


        GenericCollisionListener gcl = new GenericCollisionListener();
        getStudent().addCollisionListener(gcl);
        getStudent().addCollisionListener(new GenericCollisionListener());

    }

    }