package game;
import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;

public class NextLevel implements CollisionListener {
    private GameLevel level;
    private Game game;
    public NextLevel(GameLevel level, Game game){
        this.level = level;
        this.game = game;
    }
    @Override
    public void collide(CollisionEvent e) {
        //if student collided with the star
        //goToNextLevel
        if (e.getOtherBody() instanceof Star){
            game.goToNextLevel();
        }
    }
}
