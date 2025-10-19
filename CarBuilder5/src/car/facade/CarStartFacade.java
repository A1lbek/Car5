package car.facade;

public class CarStartFacade {
    private final Engine engine;
    private final FuelPump fuelPump;
    private final Electronics electronics;

    public CarStartFacade() {
        this.engine = new Engine();
        this.fuelPump = new FuelPump();
        this.electronics = new Electronics();
    }

    public void startCar() {
        System.out.println("\n--- Starting Car ---");
        electronics.powerOn();
        fuelPump.pump();
        engine.start();
        System.out.println("Car is ready to go!");
    }
}
