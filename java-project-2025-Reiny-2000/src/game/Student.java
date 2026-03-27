package game;

import city.cs.engine.*;

public class Student extends Walker {
    private static final Shape studentShape = new BoxShape(1,2);

    /**
     * Addition of multiple new PNG images of different ways the character can move.
     */
    private static BodyImage idleR =new BodyImage("data/idleR.png", 4f);
    private static BodyImage idleL =new BodyImage("data/idleL.png", 4f);
    private static BodyImage medium_walkL =new BodyImage("data/Medium_WalkL.png", 4f);
    private static BodyImage medium_walkR =new BodyImage("data/Medium_WalkR.png", 4f);
    private static BodyImage medium_runL =new BodyImage("data/Medium_RunL.png", 3.5f);
    private static BodyImage medium_runR =new BodyImage("data/Medium_RunR.png", 3.5f);
    private static BodyImage jumpingR =new BodyImage("data/JumpingR.png",4f);
    private static BodyImage jumpingL =new BodyImage("data/JumpingL.png",4f);
    private static BodyImage fallingR =new BodyImage("data/FallingR.png",4f);
    private static BodyImage fallingL =new BodyImage("data/FallingL.png",4f);
    private static BodyImage climbingR =new BodyImage("data/ClimbingR.png",4f);
    private static BodyImage climbingL =new BodyImage("data/ClimbingL.png",4f);
    private static BodyImage fastest_runL =new BodyImage("data/Fastest_RunL.png",3f);
    private static BodyImage fastest_runR =new BodyImage("data/Fastest_RunR.png",3f);

    public Student (GameLevel world) {
        super(world, studentShape);
        addImage(idleR);
    }

    /**
     * Making each of the images their own separate getter method such that they can be used whenever needed.
     *
     * @return
     */


    public AttachedImage getIdleR()
    {
        removeAllImages();
        return addImage(idleR);

    }
    public AttachedImage getIdleL()
    {
        removeAllImages();
        return addImage(idleL);

    }

    public AttachedImage getMediumWalkL()
    {
        removeAllImages();
        return addImage(medium_walkL);

    }

    public AttachedImage getMediumWalkR()
    {
        removeAllImages();
        return addImage(medium_walkR);

    }

    public AttachedImage getMediumRunR()
    {
        removeAllImages();
        return addImage(medium_runR);

    }

    public AttachedImage getMediumRunL()
    {
        removeAllImages();
        return addImage(medium_runL);

    }
    public AttachedImage getJumpingR()
    {
        removeAllImages();
        return addImage(jumpingR);

    }


    public AttachedImage getJumpingL()
    {
        removeAllImages();
        return addImage(jumpingL);

    }

    public AttachedImage getFallingR()
    {
        removeAllImages();
        return addImage(fallingR);

    }

    public AttachedImage getFallingL()
    {
        removeAllImages();
        return addImage(fallingL);

    }

    public AttachedImage getClimbingR()
    {
        removeAllImages();
        return addImage(climbingR);

    }

    public AttachedImage getClimbingL()
    {
        removeAllImages();
        return addImage(climbingL);

    }

    public AttachedImage getFastestRunL()
    {
        removeAllImages();
        return addImage(fastest_runL);

    }

    public AttachedImage getFastestRunR()
    {
        removeAllImages();
        return addImage(fastest_runR);

    }



}
