package GUI;

import Logistics.Car;

public class FactoryMethodCar {
    public static void main(String[] args) {
        CarFactory sedanFactory = new SedanFactory();
        Car sedan = sedanFactory.createCar();
        sedan.drive();
        CarFactory suvFactory = new SUVFactory();
        Car SUV = suvFactory.createCar();
        SUV.drive();
        CarFactory coupeFactory = new CoupeFactory();
        Car coupe = coupeFactory.createCar();
        coupe.drive();
    }
}
