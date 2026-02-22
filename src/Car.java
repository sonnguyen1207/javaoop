public class Car {
    // Attributes
    private String brand;
    private int gasLevel = 0;
    private int speed = 0;
    private boolean engineRunning = false;
    private int tyreCount;  
    private static int carCount = 0;
    private static int totalTyreCount = 0;

    //Constriuctors
    public Car()
    {
        this("No brand", 0, 4);
    }

    public Car(String brand, int gasLevel, int tyreCount)
    {
        this.brand = brand;
        this.gasLevel = gasLevel;
        this.tyreCount = tyreCount;

        this.speed = 0;
        this.engineRunning = false;
        
        Car.totalTyreCount += tyreCount;
        Car.carCount++;
    }

    public static int getCarCount()
    {
        return Car.carCount;
    }
    // getter and setter for total type count - no negative
    public static int getTotalTyreCount()
    {
        return Car.totalTyreCount;
    }
    public void setTotalTypeCount(int totalTypeCount){
        if(totalTypeCount<0){
            Car.totalTypeCount = 0;
        }else{
            Car.totalTypeCount = totalTypeCount;
        }
    }

    // Functions = Methods
    public String getBrand()
    {
        return this.brand;
    }
    public void setBrand(String brand)
    {
        this.brand = brand;
    }
    // getter and setter for gas lever - no negative
    public int getGasLevel()
    {
        return this.gasLevel;
    }

    public void setGasLevel(int gasLevel)
    {
        if (gasLevel < 0)
        {
            this.gasLevel = 0;
        }
        else
        {
            this.gasLevel = gasLevel;
        }
    }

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
