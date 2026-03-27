package game;

import city.cs.engine.*;

public class Star extends StaticBody {
    private static final Shape StarShape = new BoxShape(0.1f, 0.1f);

    private static BodyImage idle = new BodyImage("data/Star.gif", 2f);


    public Star(GameLevel world) {
        super(world, StarShape);
        addImage(idle);
    }


    public AttachedImage getIdle() {
        removeAllImages();
        return addImage(idle);

    }


}