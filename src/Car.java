import java.awt.Color;

public abstract class Car implements Movable, ReadableCar {

    private int nrDoors; // nmbr of car doors
    private double enginePower; // car engine power
    private double currentSpeed; // car current speed
    private Color color; // car color
    private String modelName; // car model
    private String imagePath;
    private int width;
    private int height;

    public Car(int nrDoors, double enginePower,
               Color color, String modelName, int startPositionX, int startPositionY, int width, int height, String imagePath)
    {
        this.nrDoors = nrDoors;
        this.enginePower = enginePower;
        this.color = color;
        this.modelName = modelName;
        this.x = startPositionX;
        this.y = startPositionY;
        this.width = width;
        this.height = height;
        this.imagePath = imagePath;

        stopEngine();
    }

    //Getters
    public int getWidth()
    {
        return width;
    }
    public int getHeight()
    {
        return height;
    }

    public String getImagePath()
    {
        return imagePath;
    }

    public int getNrDoors() {
        return nrDoors;
    }

    public double getEnginePower() {
        return enginePower;
    }

    public double getCurrentSpeed() {
        return currentSpeed;
    }

    protected void scaleCurrentSpeed(double factor) {
        currentSpeed *= factor;
    }

    public Color getColor() {
        return color;

    }

    public String getModelName() {
        return modelName;
    }

    //Setter
    public void setColor(Color color) {
        this.color = color;
    }

    //Engine
    public void startEngine() {
        currentSpeed = 0.1;
    }

    public void stopEngine() {
        currentSpeed = 0;
    }

    //abstract --> each subclass gives its own speedfactor()
    protected abstract double speedFactor();

    //New speed = CurrentSpeed(0.1) + SpeedFactor(1.25) * Amount(10)
    private void incrementSpeed(double amount) {
        double newSpeed = currentSpeed + speedFactor() * amount;

        //T4
        if (newSpeed > enginePower) {
            currentSpeed = enginePower; //speed cannot exceed enginepower
        } else {
            currentSpeed = newSpeed;
        }
    }


    private void decrementSpeed(double amount) {
        double newSpeed = currentSpeed - speedFactor() * amount;

        if (newSpeed < 0){
            currentSpeed = 0;
        } else {
            currentSpeed = newSpeed;
        }
    }


    //Public methods
    public void gas(double amount) {
        //T4 Sanity Checks
        if (amount < 0 || amount > 1) {
            return; //stops the method, if amount is invalid -> method do nothing
        }
        incrementSpeed(amount);
    }

    public void brake(double amount) {
        //T4
        if (amount < 0 || amount > 1) {
            return; //stops the method, if amount is invalid -> method do nothing
        }
        decrementSpeed(amount);

    }

    //Task 2
    //Movable
    private double x;
    private double y;
    private int direction = 1;

    //@Override
    public void turnRight()
    {
        direction = (direction + 1) % 4;
    }

    //@Override
    public void turnLeft()
    {
        direction = (direction + 3) % 4;

        //Add 3 instead of sub 1 --> never becomes negative
    }

    //@Override
    public void move()
    {
        if (direction == 0)
        {
            y -= getCurrentSpeed(); // North = up on screen (y decreases)
        } else if (direction == 1) {
            x += getCurrentSpeed(); // East = right
        } else if (direction == 2) {
            y += getCurrentSpeed(); // South = down on screen (y increases)
        } else if (direction == 3) {
            x -= getCurrentSpeed(); // West = left
        }
    }

    //Getters
    public int getX(){ return (int) Math.round(x); }

    public int getY() {
         return (int) Math.round(y);
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    }
