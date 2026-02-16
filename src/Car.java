public class Car {
    // Attributes
    public String brand;
    public int gasLevel = 0;
    private int speed = 0;
    private boolean engineRunning = false;
    private int tyreCount;  
    private static int carCount = 0;
    private static int totalTyreCount = 0;

    //Constriuctors
    public Car()
    {
        this.brand = "No brand";
        this.gasLevel = 0;
        this.speed = 0;
        this.engineRunning = false;
        Car.carCount++;
    }

    public Car(String brand, int gasLevel, int tyreCount)
    {
        this.brand = brand;
        this.gasLevel = gasLevel;
        this.speed = 0;
        this.engineRunning = false;
        this.tyreCount = tyreCount;
        Car.totalTyreCount += tyreCount;
        Car.carCount++;
    }

    public static int getCarCount()
    {
        return Car.carCount;
    }

    public static int getTotalTyreCount()
    {
        return Car.totalTyreCount;
    }

    // Functions = Methods
    public String retHelloMessage(String name)
    {
        return "Hello " + name + ", welcome to your car: " + brand + ", " + gasLevel + "% full.";
    }

    public void startEngine()
    {
        this.engineRunning = true;
    }

    public void stopEngine()
    {
        this.engineRunning = false;
        this.speed = 0;
    }

    public boolean isEngineRunning()
    {
        return this.engineRunning;
    }

    public void accelerate()
    {
        this.speed += 10;
    }

    public void brake()
    {
        this.speed -= 10;
        if (this.speed < 0)
        {
            this.speed = 0;
        }
    }

    public int getSpeed()
    {
        return this.speed;
    }
}