import command.*;
import controller.ConsoleMenu;
import service.DeviceManager;

public class Main {
    public static void main(String[] args) {
        // Створення Отримувача (Receiver)
        DeviceManager deviceManager = new DeviceManager();

        // Створення Викличника (Invoker)
        ConsoleMenu menu = new ConsoleMenu(deviceManager);


        System.out.println("Програма управління електроприладами запущена.");
        menu.run();
    }
}