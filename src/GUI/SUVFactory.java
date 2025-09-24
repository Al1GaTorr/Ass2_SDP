package GUI;

import Logistics.Car;
import Logistics.SUV;

public class SUVFactory extends CarFactory {
    @Override
    public Car createCar() {
        return new SUV();
    }
}
