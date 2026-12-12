public class CCTVCamera extends SmartDevice {
    private boolean recording;

    public CCTVCamera() {
        super("CCTV Camera");
    }

    public void startRecording() {
        if (isOn()) {
            recording = true;
            System.out.println("CCTV recording started.");
        } else {
            throw new IllegalStateException("Turn on CCTV before recording.");
        }
    }

    public void stopRecording() {
        recording = false;
        System.out.println("CCTV recording stopped.");
    }

    @Override
    public void turnOff() {
        super.turnOff();
        recording = false;
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("CCTV: ON");
        } else {
            System.out.println("CCTV: OFF");
        }
    }

    @Override
    public void displayDetails() {
        if (recording) {
            System.out.println("Recording: Yes");
        } else {
            System.out.println("Recording: No");
        }
    }
}
