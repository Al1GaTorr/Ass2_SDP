package GUI;
import Logistics.*;

public class EconomCarPartsFactory implements CarPartsFactory {
    @Override
    public Engine createEngine() {
        return new EconomEngine();
    }
    @Override
    public Tire createTire() {
        return new EconomTire();
    }
}
