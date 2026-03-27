package game;

import city.cs.engine.*;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.swing.JFrame;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 *  Main game entry point
 */
public class Game {
    private GameLevel level;
    private GameView view;
    private StudentController controller;
    private long initial_time = System.currentTimeMillis();
    /** Initialise a new Game. */
    public Game() {


        // initialize level to Level1
        level = new Level1(this);

        //3. make a view to look into the game world

        view = new GameView(level, 968, 575);
        //UserView view2 = new UserView(world, 200, 200);
        view.setZoom(20);
        //code that creates bodies was moved
        //in the GameWorld constructor

        //optional: draw a 1-metre grid over the view
        // view.setGridResolution(1);


        //4. create a Java window (frame) and add the game
        //   view to it
        final JFrame frame = new JFrame("City Game");
        frame.add(view);

        // enable the frame to quit the application
        // when the x button is pressed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        // don't let the frame be resized
        frame.setResizable(false);
        // size the frame to fit the world view
        frame.pack();
        // finally, make the frame visible
        frame.setVisible(true);

        //optional: uncomment this to make a debugging view
        JFrame debugView = new DebugViewer(level, 500, 500);


        //we get access to the student character from the world (world.getStudent())
        //and pass into the constructor of the StudentController; now our
        //StudentController object (named controller) has access to the student!

        controller = new StudentController(level.getStudent());
        view.addKeyListener(controller);
        //view.addMouseListener(new GiveFocus(view));


        // start our game world simulation!
        level.start();
        view.requestFocus();
        level.addStepListener(new Tracker(view, level.getStudent()));
    }

        public void goToNextLevel() {
            if (level instanceof Level1){
                level.stop();
                level = new Level2(this);
                //level now refer to the new level
                view.setWorld(level);
                level.start();
                view.requestFocus();
                level.addStepListener(new Tracker(view, level.getStudent()));
                controller = new StudentController(level.getStudent());
                view.addKeyListener(controller);
            }
            else if (level instanceof Level2) {
                level.stop();
                level = new Level3(this);
                view.setWorld(level);
                level.start();
                view.requestFocus();
                level.addStepListener(new Tracker(view, level.getStudent()));
                controller = new StudentController(level.getStudent());
                view.addKeyListener(controller);
            }
             else if (level instanceof Level3) {
                level.stop();
                level = new Level4(this);
                view.setWorld(level);
                level.start();
                view.requestFocus();
                level.addStepListener(new Tracker(view, level.getStudent()));
                controller = new StudentController(level.getStudent());
                view.addKeyListener(controller);
            }
             else if (level instanceof Level4) {
                level.stop();
                level = new Level5(this);
                view.setWorld(level);
                level.start();
                view.setZoom(15);
                view.requestFocus();
                level.addStepListener(new Tracker(view, level.getStudent()));
                controller = new StudentController(level.getStudent());
                view.addKeyListener(controller);
            }

             else if (level instanceof Level5) {
                System.out.println("Game Completed in: " + (System.currentTimeMillis() - initial_time) / 1000 + " seconds!");
                System.exit(0);
            }




    }







    /** Run the game. */
    public static void main(String[] args) {

        new Game();


    }
}

