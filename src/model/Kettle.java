package model;

public class Kettle extends Appliance {

    private double volume; // Об'єм в літрах

    public Kettle(String name, int power, double volume) {
        super(name, power);
        this.volume = volume;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println(getName() + " (чайник) увімкнено. Почав кип'ятити " + volume + "л води.");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println(getName() + " (чайник) вимкнено (вода закипіла або вимкнено примусово).");
    }

    public double getVolume() {
        return volume;
    }

    @Override
    public String toString() {
        return "Kettle{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", isOn=" + isOn +
                ", volume=" + volume +
                '}';
    }
}