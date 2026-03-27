package game;
import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;
import javax.swing.plaf.ColorUIResource;
import java.awt.*;
import static java.lang.Math.sin;

public class Level2 extends GameLevel{
    public Level2(Game game) {
        super(game);

        getStudent().setPosition(new Vec2(0,-10));
        getStar().setPosition(new Vec2(10,-5));

        /* create level specific platforms, enemies,
           pickups, collision listeners, etc.*/

        Shape shape = new BoxShape(16, 0.5f);

        StaticBody ground = new StaticBody(this, shape);
        ground.setPosition(new Vec2(0f, -11.5f));
        ground.setFillColor(ColorUIResource.white);

        Shape ball = new CircleShape(0.25f);

        DynamicBody snowball = new DynamicBody(this,ball);
        snowball.setPosition(new Vec2(2,-6f));
        snowball.setFillColor(Color.white);
        snowball.setLineColor(Color.white);
       // snowball.setGravityScale(0);

        DynamicBody snowball2 = new DynamicBody(this,ball);
        snowball2.setPosition(new Vec2(-2,-1f));
        snowball2.setFillColor(Color.white);
        snowball2.setLineColor(Color.white);
       // snowball2.setGravityScale(0);


        DynamicBody snowball3 = new DynamicBody(this,ball);
        snowball3.setPosition(new Vec2(-2,4f));
        snowball3.setFillColor(Color.white);
        snowball3.setLineColor(Color.white);
       // snowball3.setGravityScale(0);

        DynamicBody snowball4 = new DynamicBody(this,ball);
        snowball4.setPosition(new Vec2(5,1f));
        snowball4.setFillColor(Color.white);
        snowball4.setLineColor(Color.white);
       // snowball4.setGravityScale(0);


        DynamicBody snowball5 = new DynamicBody(this,ball);
        snowball5.setPosition(new Vec2(3,6f));
        snowball5.setFillColor(Color.white);
        snowball5.setLineColor(Color.white);

        DynamicBody snowball6 = new DynamicBody(this,ball);
        snowball6.setPosition(new Vec2(-4,8f));
        snowball6.setFillColor(Color.white);
        snowball6.setLineColor(Color.white);

        // The following was trying to make moveable platforms that follows sine wave movement.
//        long initial_time = System.currentTimeMillis();
//        int counter = 0;
//        while (counter < 1000) {
//            if ((System.currentTimeMillis() - initial_time)/1000 < 5) {
//                float amount1 = (float) (5 * sin(counter * 5));
//                float amount2 = (float) (5 * sin(counter * 5));
//                float amount3 = (float) (5 * sin(counter * 5));
//                snowball.setLinearVelocity(new Vec2(amount1, 0));
//                snowball2.setLinearVelocity(new Vec2(amount2, 0));
//                snowball3.setLinearVelocity(new Vec2(amount3, 0));
//                initial_time = System.currentTimeMillis();
//                counter++;
//            }
//            System.out.println(System.currentTimeMillis() - initial_time);
//            }



        Shape deathfloorShape = new BoxShape(100,0.05f);
        StaticBody deathfloor = new StaticBody(this, deathfloorShape);
        deathfloor.setFillColor(Color.red);
        deathfloor.setPosition(new Vec2(0,-30f));

        CharacterDestruction death = new CharacterDestruction(getStudent());
        deathfloor.addCollisionListener(death);

        GenericCollisionListener gcl = new GenericCollisionListener();
        getStudent().addCollisionListener(gcl);
        getStudent().addCollisionListener(new GenericCollisionListener());




    }


}