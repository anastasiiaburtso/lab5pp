package model;

public class Fridge extends Appliance {

    private int temperature;

    public Fridge(String name, int power, int temperature) {
        super(name, power); // Виклик конструктора базового класу Appliance
        this.temperature = temperature;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println(getName() + " (холодильник) увімкнено. Встановлена температура: " + temperature + "°C");
    }

    @Override
    public void turnOff() {
        // Холодильники зазвичай не вимикають, але метод має бути
        this.isOn = false;
        System.out.println(getName() + " (холодильник) вимкнено.");
    }

    // Власні методи (за потреби)
    public int getTemperature() {
        return temperature;
    }

    @Override
    public String toString() {
        // Перевизначаємо toString, щоб додати нове поле
        return "Fridge{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", isOn=" + isOn +
                ", temperature=" + temperature +
                '}';
    }
}