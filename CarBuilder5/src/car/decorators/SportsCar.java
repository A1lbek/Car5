package car.decorators;

import car.Car;
import car.CarDecorator;

public class SportsCar extends CarDecorator {
    public SportsCar(Car car) {
        super(car);
    }

    @Override
    public void assemble() {
        super.assemble();
        System.out.print(" + Sports Package");
    }
}
