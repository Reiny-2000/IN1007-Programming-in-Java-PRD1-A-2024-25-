package game;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import org.jbox2d.common.Vec2;

/**
 * Most of these animation changes are based on key presses and releases.
 * Two somewhat unique abilities (Dashing (Long Jumping), and Super Jump).
 */


public class StudentController implements KeyListener {
    Student student;

    public StudentController(Student student) {
        this.student = student;


    }


    @Override
    public void keyTyped(KeyEvent e) {
    }


    java.util.ArrayList<Integer> previous_keys = new java.util.ArrayList<>();


    /**
     * These two getters and a setter was necessary since my previous iteration made it such that one counter was out of scope of the other (for the Dash ability cooldowns).
     * Counter was necessary in order to allow the initial dash / super jump to not have any cooldown.
     */

    int counter = 0;
    public int counter_adder(){
        counter++;
        return counter;
    }

    long initial_time = 0;

    public void time_setter(){
        initial_time = System.currentTimeMillis();
    }
    public long time_getter(){
        return initial_time;

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        /**
         * This was necessary to allow 'multiple' key inputs 'simultaneously', though this turned out more like a sequence of keys to be pressed.
         */
        previous_keys.add(code);
        System.out.println(previous_keys);
        int last_key = 0;
        if (previous_keys.size() > 1) {
            last_key = (previous_keys.get(previous_keys.size() - 2));
            System.out.println(last_key);
            previous_keys.remove(0);
        }

        if ((code == KeyEvent.VK_W || code == KeyEvent.VK_SPACE) && last_key == KeyEvent.VK_D ) {
            if (student.getLinearVelocity().x > 0){
                student.getJumpingR();

            }
            else{
                student.getIdleR();
            }
            student.jump(9);
            System.out.println("Velocity" + student.getLinearVelocity().y);


        }

        else if ((code == KeyEvent.VK_W || code == KeyEvent.VK_SPACE) && last_key == KeyEvent.VK_A) {


            if (student.getLinearVelocity().x < 0){
                student.getJumpingL();

            }
            else{
                student.getIdleL();
            }

            student.jump(9);
            System.out.println("Velocity" + student.getLinearVelocity().y);


        }
        else if (code == KeyEvent.VK_W || code == KeyEvent.VK_SPACE)  {
            student.jump(9);
            System.out.println("Velocity" + student.getLinearVelocity().y);

        }





        if (code == KeyEvent.VK_D) {

            student.startWalking(6);
            System.out.println("Velocity" + student.getLinearVelocity().x);
        }

        if (code == KeyEvent.VK_A) {
            student.startWalking(-6);
            System.out.println("Velocity" + student.getLinearVelocity().x);

        }

        // Dash Right Ability

        if (code == KeyEvent.VK_SHIFT && last_key == KeyEvent.VK_D) {
            if (counter == 0) {
                time_setter();
                student.setGravityScale(0.85f);
                student.setLinearVelocity(new Vec2(11f + student.getLinearVelocity().x, 0));
                student.setGravityScale(1);
                counter_adder();
            }
            long New_Time = System.currentTimeMillis();
            if ((New_Time - time_getter()) / 1000 >= 2.5) {
                time_setter();
                student.setGravityScale(0.85f);
                student.setLinearVelocity(new Vec2(11f + student.getLinearVelocity().x, 0));
                student.setGravityScale(1);
            }


        }

        // Dash Left Ability

        if (code == KeyEvent.VK_SHIFT && last_key == KeyEvent.VK_A){
            if (counter == 0) {
                time_setter();
                student.setGravityScale(0.85f);
                student.setLinearVelocity(new Vec2(-11f + student.getLinearVelocity().x, 0));
                student.setGravityScale(1);
                counter_adder();
            }
            long New_Time = System.currentTimeMillis();
            if ((New_Time - time_getter()) / 1000 >= 2.5) {
                time_setter();
                student.setGravityScale(0.85f);
                student.setLinearVelocity(new Vec2(-11f + student.getLinearVelocity().x, 0));
                student.setGravityScale(1);

            }


        }

        // Super Jump Ability

        if (    code == KeyEvent.VK_F
                && student.getLinearVelocity().y == 0
                && student.getLinearVelocity().x < 3 && student.getLinearVelocity().x > -3
        )
        {
            if (counter == 0) {
                time_setter();
                student.jump(12);
                counter_adder();
            }
            long New_Time = System.currentTimeMillis();
            if ((New_Time - time_getter()) / 1000 >= 6) {
                time_setter();
                student.jump(12);
            }


        }


        if (student.getLinearVelocity().x > 3 && student.getLinearVelocity().x <= 5.9) {
            student.getMediumWalkR();
        }

        if (student.getLinearVelocity().x > 5.9 && student.getLinearVelocity().x <= 10) {
            student.getMediumRunR();
        }


        if (student.getLinearVelocity().x < -3 && student.getLinearVelocity().x >= -5.9) {
            student.getMediumWalkL();
        }
        if (student.getLinearVelocity().x < -5.9 && student.getLinearVelocity().x >= -10) {
            student.getMediumRunL();
        }


        if (student.getLinearVelocity().x > 10 && student.getLinearVelocity().x <= 15.9) {
            student.getFastestRunR();
        }
        if (student.getLinearVelocity().x < -10 && student.getLinearVelocity().x >= -15.9) {
            student.getFastestRunL();
        }

        if ((code == KeyEvent.VK_W || code == KeyEvent.VK_SPACE) && last_key == KeyEvent.VK_D && student.getLinearVelocity().x == 0 && student.getBodiesInContact().size() > 0){
            student.getClimbingR();
        }
        if ((code == KeyEvent.VK_W || code == KeyEvent.VK_SPACE) && last_key == KeyEvent.VK_A && student.getLinearVelocity().x == 0 && student.getBodiesInContact().size() > 0){
            student.getClimbingL();
        }

    }


    @Override
    public void keyReleased(KeyEvent e)  {


        if (e.getKeyCode() == KeyEvent.VK_A) {

            student.getIdleL();
            student.stopWalking();

        }
        if (e.getKeyCode() == KeyEvent.VK_D) {
            student.getIdleR();

            student.stopWalking();
        }

        if (student.getLinearVelocity().y < 0 && student.getLinearVelocity().x > 0) {
            student.getFallingR();

        }

        if (student.getLinearVelocity().y < 0 && student.getLinearVelocity().x < 0) {
            student.getFallingL();

        }
    }

}
