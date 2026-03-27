package game;

import city.cs.engine.World;

public abstract class GameLevel extends World {
    private Student student;
    private Star star;
    public GameLevel(Game game){
        student = new Student(this);
        star = new Star(this);
        student.addCollisionListener(new NextLevel(this,game));
    }
    public Student getStudent(){
        return student;
    }
    public Star getStar(){
        return star;
    }

   // public abstract boolean isComplete();
}


