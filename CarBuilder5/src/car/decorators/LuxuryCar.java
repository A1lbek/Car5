package car.decorators;

import car.Car;
import car.CarDecorator;

public class LuxuryCar extends CarDecorator {
    public LuxuryCar(Car car) {
        super(car);
    }

    @Override
    public void assemble() {
        super.assemble();
        System.out.print(" + Luxury Package");
    }
}
