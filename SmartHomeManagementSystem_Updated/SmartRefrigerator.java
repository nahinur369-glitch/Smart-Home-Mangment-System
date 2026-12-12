public class SmartRefrigerator extends SmartDevice implements Adjustable {
    private int temperature;

    public SmartRefrigerator() {
        this(4);
    }

    public SmartRefrigerator(int temperature) {
        super("Refrigerator");
        adjust(temperature);
    }

    public void adjust(int value) {
        if (value < -10 || value > 10) {
            throw new IllegalArgumentException("Temperature must be between -10 and 10.");
        }
        temperature = value;
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("Refrigerator: ON");
        } else {
            System.out.println("Refrigerator: OFF");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Temperature: " + temperature + " C");
    }
}
