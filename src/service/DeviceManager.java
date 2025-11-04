package service;

// Отримувач (Receiver) у паттерні "Команда". Містить всю логіку для управління приладами.
public class DeviceManager {

    // List<Appliance> у наступній лабораторні

    public void loadData() {
        System.out.println("...[Логіка] Завантаження даних з файлу...");
    }

    public void showAllAppliances() {
        System.out.println("...[Логіка] Показ списку всіх приладів...");
    }

    public void addAppliance() {
        System.out.println("...[Логіка] Додавання нового приладу...");
    }

    public void removeAppliance() {
        System.out.println("...[Логіка] Видалення приладу...");
    }

    public void toggleApplianceState() {
        System.out.println("...[Логіка] Увімкнення/Вимкнення приладу...");
    }

    public void calculateTotalPower() {
        System.out.println("...[Логіка] Розрахунок сумарної потужності увімкнених приладів...");
    }

    public void sortByPower() {
        System.out.println("...[Логіка] Сортування приладів за потужністю...");
    }

    public void findByPowerRange() {
        System.out.println("...[Логіка] Пошук приладів у діапазоні потужності...");
    }

    public void saveData() {
        System.out.println("...[Логіка] Збереження даних у файл...");
    }

    public void showHelp() {
        System.out.println("    Довідка    ");
        System.out.println("Це програма для управління домашніми електроприладами.");
        System.out.println("Ви можете додавати, видаляти, сортувати прилади та рахувати потужність.");
    }

    public void exit() {
        System.out.println("Завершення роботи програми.");
        System.exit(0);
    }
}