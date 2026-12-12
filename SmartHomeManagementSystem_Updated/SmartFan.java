public class SmartFan extends SmartDevice implements Adjustable {
    private int speed;

    public SmartFan() {
        this(2);
    }

    public SmartFan(int speed) {
        super("Smart Fan");
        adjust(speed);
    }

    public void adjust(int value) {
        if (value < 0 || value > 5) {
            throw new IllegalArgumentException("Fan speed must be between 0 and 5.");
        }
        speed = value;
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("Fan: ON");
        } else {
            System.out.println("Fan: OFF");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Fan Speed: " + speed);
    }
}
