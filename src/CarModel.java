import java.util.ArrayList;
import java.util.List;

public class CarModel implements ReadableCarModel
{
    private List<Car> cars = new ArrayList<>();
    private List<ModelObserver> observers = new ArrayList<>();
    private int width;
    private int height;

    public CarModel(int width, int height)
    {
        this.width = width;
        this.height = height;
    }

    public List<ReadableCar> getCars()
    {
        return new ArrayList<>(cars);
    }


    public void addObserver(ModelObserver observer)
    {
        observers.add(observer);
    }

    public void addCar(Car car)
    {
        cars.add(car);
        notifyObservers();
    }

    public void moveAll()
    {
        for (Car car  : cars)
        {
            if (car.getY() < 0 ||
                    car.getX() < 0 ||
                    car.getY() + car.getHeight() > height ||
                    car.getX() + car.getWidth()  > width)
            {
                car.turnRight();
                car.turnRight();
                car.move();
            }
            else
            {
                car.move();
            }
        }
        notifyObservers();
    }

    public void gasAll(double amount)
    {
        for (Car car : cars)
        {
            car.gas(amount);
        }
        notifyObservers();
    }

    public void brakeAll(double amount)
    {
        for (Car car : cars)
        {
            car.brake(amount);
        }
        notifyObservers();
    }

    public void turnAllLeft()
    {
        for (Car car : cars)
        {
            car.turnLeft();
        }
        notifyObservers();
    }

    public void turnAllRight()
    {
        for (Car car : cars)
        {
            car.turnRight();
        }
        notifyObservers();
    }

    public void turboAll(boolean on)
    {
        for (Car car : cars)
        {
            if (car instanceof Saab95 saab95)
            {
                if (on)
                {
                    saab95.setTurboOn();
                }
                else
                {
                    saab95.setTurboOff();
                }
            }
        }
        notifyObservers();
    }

    private void notifyObservers()
    {
        for (ModelObserver observer : observers)
        {
            observer.modelUpdated();
        }
    }
}
