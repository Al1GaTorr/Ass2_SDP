public class SportCarPartsFactory implements CarPartsFactory{
    @Override
    public Engine createEngine() {
        return new SportEngine();
    }
    @Override
    public Tire createTire() {
        return new SportTire();
    }
}
