package controller;

import command.*;
import service.DeviceManager;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleMenu {
    private final Map<String, Command> commands = new HashMap<>();
    private final Scanner scanner = new Scanner(System.in);
    private DeviceManager deviceManager;

    public ConsoleMenu(DeviceManager deviceManager) {
        this.deviceManager = deviceManager;
        init();
    }

    // Метод для реєстрації команд у меню
    public void registerCommand(String key, Command command) {
        commands.put(key, command);
    }

    public void run() {
        while (true) {
            showMenu();
            String choice = scanner.nextLine();

            Command command = commands.get(choice);

            if (command != null) {
                command.execute();
            } else {
                System.out.println("Неправильний вибір. Будь ласка, спробуйте ще раз.");
            }
        }
    }

    public void init(){
        // Всі команди і зареєструвати їх у Викличника
        registerCommand("1", new LoadDataCommand(deviceManager));
        registerCommand("2", new ShowAllAppliancesCommand(deviceManager));
        registerCommand("3", new AddApplianceCommand(deviceManager));
        registerCommand("4", new RemoveApplianceCommand(deviceManager));
        registerCommand("5", new ToggleApplianceStateCommand(deviceManager));
        registerCommand("6", new CalculateTotalPowerCommand(deviceManager));
        registerCommand("7", new SortByPowerCommand(deviceManager));
        registerCommand("8", new FindByPowerRangeCommand(deviceManager));
        registerCommand("9", new SaveDataCommand(deviceManager));
        registerCommand("10", new ShowHelpCommand(deviceManager));
        registerCommand("0", new ExitCommand(deviceManager));

    }

    private void showMenu() {
        System.out.println("\n      МЕНЮ УПРАВЛІННЯ ЕЛЕКТРОПРИЛАДАМИ     ");
        System.out.println("1. Завантажити дані з файлу");
        System.out.println("2. Показати список приладів");
        System.out.println("3. Додати прилад");
        System.out.println("4. Видалити прилад");
        System.out.println("5. Увімкнути/Вимкнути прилад");
        System.out.println("6. Розрахувати сумарну потужність");
        System.out.println("7. Відсортувати прилади за потужністю");
        System.out.println("8. Знайти прилади за діапазоном потужності");
        System.out.println("9. Зберегти дані у файл");
        System.out.println("10. Довідка");
        System.out.println("0. Вихід");
        System.out.print("Ваш вибір: ");
    }
}