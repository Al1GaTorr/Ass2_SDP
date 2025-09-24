package GUI;

import Logistics.Car;
import Logistics.Coupe;

public class CoupeFactory extends CarFactory {
    @Override
    public  Car createCar() {
        return new Coupe();
    }
}
