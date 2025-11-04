package model;

public class Lamp extends Appliance {

    private int brightness; // Яскравість у %

    public Lamp(String name, int power, int brightness) {
        super(name, power);
        this.brightness = (brightness > 0 && brightness <= 100) ? brightness : 100;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println(getName() + " (лампа) увімкнена. Яскравість: " + brightness + "%");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println(getName() + " (лампа) вимкнена.");
    }

    public int getBrightness() {
        return brightness;
    }

    @Override
    public String toString() {
        return "Lamp{" +
                "name='" + name + '\'' +
                ", power=" + power +
                ", isOn=" + isOn +
                ", brightness=" + brightness +
                '}';
    }
}