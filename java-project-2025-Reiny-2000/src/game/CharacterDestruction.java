    package game;

import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;

    /**
     * Changed it from the player deleting the object, to the object deleting the player.
     */

public class CharacterDestruction implements CollisionListener {
    private Student student;



    public CharacterDestruction(Student s) {
        this.student = s;

    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Student) {
            e.getOtherBody().destroy();

        }
    }
}
