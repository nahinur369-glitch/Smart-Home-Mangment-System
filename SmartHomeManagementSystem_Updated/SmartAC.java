public class SmartAC extends SmartDevice implements Adjustable {
    private int temperature;

    public SmartAC() {
        this(24);
    }

    public SmartAC(int temperature) {
        super("Smart AC");
        adjust(temperature);
    }

    public void adjust(int value) {
        if (value < 16 || value > 30) {
            throw new IllegalArgumentException("AC temperature must be between 16 and 30.");
        }
        temperature = value;
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("AC: ON");
        } else {
            System.out.println("AC: OFF");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Temperature: " + temperature + " C");
    }
}
