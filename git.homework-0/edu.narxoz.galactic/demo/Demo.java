package edu.narxoz.galactic.demo;

import edu.narxoz.galactic.bodies.*;
import edu.narxoz.galactic.dispatcher.*;
import edu.narxoz.galactic.task.*;

public class Demo {
    public static void main(String[] args) {

        Planet earth = new Planet("Earth", 0, 0, "O2");
        SpaceStation iss = new SpaceStation("ISS", 10, 10, 5);

        DeliveryFactory lightFactory = new LightDeliveryFactory();
        DeliveryFactory heavyFactory = new HeavyDeliveryFactory();

        DeliveryTask task = new DeliveryTask(
                earth,
                iss,
                lightFactory.createCargo("Food")
        );

        Dispatcher dispatcher = new Dispatcher();

        System.out.println(dispatcher.assignTask(task, lightFactory.createDrone("L1")).reason());
        System.out.println(dispatcher.assignTask(task, heavyFactory.createDrone("H1")).ok());
        System.out.println("Time: " + task.estimateTime());
        System.out.println(dispatcher.completeTask(task).ok());
        System.out.println(task.getState());
    }
}
