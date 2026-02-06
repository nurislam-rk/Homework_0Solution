package edu.narxoz.galactic.drones;

public abstract class DroneFactory {

    public Drone create(String id, double maxPayloadKg) {
        Drone drone = createDrone(id, maxPayloadKg);
        return drone;
    }

    protected abstract Drone createDrone(String id, double maxPayloadKg);
}