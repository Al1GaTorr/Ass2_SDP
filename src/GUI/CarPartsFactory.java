package GUI;

import Logistics.Engine;
import Logistics.Tire;

public interface CarPartsFactory {
    Engine createEngine();
    Tire createTire();
}
