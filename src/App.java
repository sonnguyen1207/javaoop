public class App {
    public static void main(String[] args) throws Exception {

        Car[] carage = new Car[100];
        
        addNewCar(carage, "Toyota", 50);
        addNewCar(carage, "Saab", 60);
        addNewCar(carage, "Ferrari", 20);

        int carCount = Car.getCarCount();

        for(int i = 0; i < carCount; i++) 
        {
            Car car = carage[i];
            String msg = car.retHelloMessage("Matti");
            System.out.println(msg);
        }

        double result = Math.sqrt(carCount);
        System.out.println(result);

        System.out.println("You have total " + Car.getTotalTyreCount() + " tyres in your carage.");
    }

    public static void addNewCar(Car[] cars, String brand, int gasLevel) {
        Car newCar = new Car(brand, gasLevel, 4);
        cars[Car.getCarCount() - 1] = newCar;
    }
}