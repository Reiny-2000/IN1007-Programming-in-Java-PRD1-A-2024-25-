package game;
import city.cs.engine.BoxShape;
import city.cs.engine.Shape;
import city.cs.engine.StaticBody;
import org.jbox2d.common.Vec2;

import javax.swing.plaf.ColorUIResource;
import java.awt.*;

public class Level4  extends GameLevel{
    public Level4(Game game){
        super(game);

        getStudent().setPosition(new Vec2(0,0));
        getStar().setPosition(new Vec2(0,50));

        /* create level specific platforms, enemies,
           pickups, collision listeners, etc.*/

        Shape shape = new BoxShape(3,3);

        StaticBody sky_plate = new StaticBody(this,shape);
        sky_plate.setPosition(new Vec2(0,-1));
        sky_plate.setFillColor(Color.lightGray);

        Shape shape2 = new BoxShape(2, 4.5f);

        StaticBody sky_island = new StaticBody(this, shape2);
        sky_island.setPosition(new Vec2(5f, 10f));
        sky_island.setFillColor(ColorUIResource.lightGray);

        StaticBody sky_island2 = new StaticBody(this,shape2);
        sky_island2.setPosition(new Vec2(-5f, 20f));
        sky_island2.setFillColor(ColorUIResource.gray);

        StaticBody sky_island3 = new StaticBody(this, shape2);
        sky_island3.setPosition(new Vec2(3f, 30f));
        sky_island3.setFillColor(ColorUIResource.gray);

        StaticBody sky_island4 = new StaticBody(this, shape2);
        sky_island4.setPosition(new Vec2(-7f, 47f));
        sky_island4.setFillColor(ColorUIResource.darkGray);

        Shape deathfloorShape = new BoxShape(100,0.05f);
        StaticBody deathfloor = new StaticBody(this, deathfloorShape);
        deathfloor.setFillColor(Color.red);
        deathfloor.setPosition(new Vec2(0,-30f));

        CharacterDestruction death = new CharacterDestruction(getStudent());
        deathfloor.addCollisionListener(death);
    }

}
