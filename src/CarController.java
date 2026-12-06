import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController
{
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    private CarModel carModel;

    public CarController(CarModel carModel)
    {
        this.carModel = carModel;
    }

    public void startTimer()
    {
        if (!timer.isRunning())
        {
            timer.start();
        }
    }

    public void stopTimer()
    {
        this.timer.stop();
    }

    public void addCar(Car car)
    {
        this.carModel.addCar(car);
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            carModel.moveAll();
    }
    }


    public void gas(int amount)
    {
        double gas = ((double) amount) / 100;
        carModel.gasAll(gas);
    }

    public void brake(int amount)
    {
        double brake = ((double) amount) / 100;
        carModel.brakeAll(brake);
    }

    public void turnRight()
    {
       carModel.turnAllRight();
    }

    public void turnLeft()
    {
        carModel.turnAllLeft();
    }

    public void setTurboOn()
    {
        carModel.turboAll(true);
    }

    public void setTurboOff()
    {
        carModel.turboAll(false);
    }
}
