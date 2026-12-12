public class SmartLight extends SmartDevice implements Adjustable {
    private int brightness;

    public SmartLight() {
        this(70);
    }

    public SmartLight(int brightness) {
        super("Smart Light");
        adjust(brightness);
    }

    public void adjust(int value) {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException("Brightness must be between 0 and 100.");
        }
        brightness = value;
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("Light: ON");
        } else {
            System.out.println("Light: OFF");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Brightness: " + brightness + "%");
    }
}
