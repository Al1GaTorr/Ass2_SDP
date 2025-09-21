public class CoupeFactory extends CarFactory{
    @Override
    public Car createCar() {
        return new Coupe();
    }
}
