package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.drones.*;

public class HeavyDeliveryFactory implements DeliveryFactory {

    @Override
    public Drone createDrone(String id) {
        return new HeavyDrone(id, 100);
    }

    @Override
    public Cargo createCargo(String description) {
        return new Cargo(50, description);
    }
}
