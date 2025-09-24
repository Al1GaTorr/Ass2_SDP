package GUI;

import Logistics.Car;
import Logistics.Sedan;

public class SedanFactory extends CarFactory {
    @Override
    public Car createCar() {
        return new Sedan();
    }
}
