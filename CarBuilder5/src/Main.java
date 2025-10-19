import car.*;
import car.decorators.*;
import car.facade.*;

public class Main {
    public static void main(String[] args) {
        // === Decorator Pattern ===
        Car car = new SportsCar(new LuxuryCar(new BasicCar()));
        System.out.print("Assembling: ");
        car.assemble();

        // === Facade Pattern ===
        CarStartFacade carStart = new CarStartFacade();
        carStart.startCar();
    }
}
