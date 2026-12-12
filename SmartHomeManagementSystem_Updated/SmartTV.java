public class SmartTV extends SmartDevice {
    private int volume;
    private int channel;

    public SmartTV() {
        this(30, 1);
    }

    public SmartTV(int volume, int channel) {
        super("Smart TV");
        setVolume(volume);
        changeChannel(channel);
    }

    public void setVolume() {
        setVolume(30);
    }

    public void setVolume(int value) {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException("Volume must be between 0 and 100.");
        }
        volume = value;
    }

    public void changeChannel(int value) {
        if (value < 1) {
            throw new IllegalArgumentException("Channel must be greater than 0.");
        }
        channel = value;
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("TV: ON");
        } else {
            System.out.println("TV: OFF");
        }
    }

    @Override
    public void displayDetails() {
        System.out.println("Volume: " + volume);
        System.out.println("Channel: " + channel);
    }
}
