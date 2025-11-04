package model;

public abstract class Appliance {
    protected String name;
    protected int power;
    protected boolean isOn;

    public Appliance(String name, int power) {
        this.name = name;
        this.power = power;
        this.isOn = false; // За замовчуванням вимкнений
    }

    public abstract void turnOn();
    public abstract void turnOff();

    public int getPower() {
        return power;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Appliance{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", isOn=" + isOn +
                '}';
    }
}