public abstract class SmartDevice implements Controllable {
    private String name;
    private boolean power;

    public SmartDevice(String name) {
        this(name, false);
    }

    public SmartDevice(String name, boolean power) {
        this.name = name;
        this.power = power;
    }

    public String getName() {
        return name;
    }

    public boolean isOn() {
        return power;
    }

    public void turnOn() {
        power = true;
        System.out.println(name + " turned ON.");
    }

    public void turnOff() {
        power = false;
        System.out.println(name + " turned OFF.");
    }

    public void showStatus(String message) {
        System.out.println(message + ": " + name);
    }

    public abstract void displayDetails();
}
