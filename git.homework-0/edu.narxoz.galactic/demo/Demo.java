import edu.narxoz.galactic.bodies.*;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.drones.*;
import edu.narxoz.galactic.task.*;

public class Demo {
    public static void main(String[] args) {
        Planet earth = new Planet("Earth", 0, 0, "O2");
        SpaceStation iss = new SpaceStation("ISS", 10, 10, 5);

        Cargo cargo = new Cargo(50, "Food");
        DeliveryTask task = new DeliveryTask(earth, iss, cargo);

        LightDrone light = new LightDrone("L1", 20);
        HeavyDrone heavy = new HeavyDrone("H1", 100);

        Dispatcher dispatcher = new Dispatcher();

        System.out.println(dispatcher.assignTask(task, light).reason());
        System.out.println(dispatcher.assignTask(task, heavy).ok());
        System.out.println("Time: " + task.estimateTime());
        System.out.println(dispatcher.completeTask(task).ok());
        System.out.println(task.getState());
        System.out.println(heavy.getStatus());
    }
}