import java.util.Scanner;

public class MenuManager {
    private SmartHome smartHome;
    private Scanner scanner;
    private BatchController controller;

    public MenuManager(SmartHome smartHome, Scanner scanner) {
        this.smartHome = smartHome;
        this.scanner = scanner;
        controller = new BatchController(smartHome);
    }

    public void displayMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n========== SMART HOME MENU ==========");
            System.out.println("1. Show All Devices");
            System.out.println("2. Turn ON Device");
            System.out.println("3. Turn OFF Device");
            System.out.println("4. Manage Device");
            System.out.println("5. Turn All Devices ON");
            System.out.println("6. Turn All Devices OFF");
            System.out.println("7. Multiple Operations");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        smartHome.showAllStatus();
                        break;
                    case 2:
                        controlDevice(true);
                        break;
                    case 3:
                        controlDevice(false);
                        break;
                    case 4:
                        manageDevice();
                        break;
                    case 5:
                        controller.turnAllOn();
                        System.out.println("All devices turned ON.");
                        break;
                    case 6:
                        controller.turnAllOff();
                        System.out.println("All devices turned OFF.");
                        break;
                    case 7:
                        multipleOperations();
                        break;
                    case 8:
                        running = false;
                        controller.shutdown();
                        System.out.println("Application closed.");
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }
    }

    private void controlDevice(boolean turnOn) {
        System.out.print("Enter device name: ");
        SmartDevice device = smartHome.findDevice(scanner.nextLine());
        if (turnOn) {
            device.turnOn();
        } else {
            device.turnOff();
        }
    }

    private void manageDevice() {
        System.out.println("\n1. Smart Light  2. Smart Fan  3. Smart AC");
        System.out.println("4. Smart TV  5. Refrigerator  6. CCTV Camera");
        System.out.print("Choose device: ");
        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1: manageLight(); break;
            case 2: manageFan(); break;
            case 3: manageAC(); break;
            case 4: manageTV(); break;
            case 5: manageRefrigerator(); break;
            case 6: manageCCTV(); break;
            default: System.out.println("Invalid device choice.");
        }
    }

    private void manageLight() {
        try {
            SmartLight light = (SmartLight) smartHome.findDevice("Smart Light");
            System.out.print("Enter brightness (0-100): ");
            int value = Integer.parseInt(scanner.nextLine());
            light.adjust(value);
            light.displayDetails();
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void manageFan() {
        SmartFan fan = (SmartFan) smartHome.findDevice("Smart Fan");
        System.out.print("Enter fan speed (0-5): ");
        fan.adjust(Integer.parseInt(scanner.nextLine()));
        fan.displayDetails();
    }

    private void manageAC() {
        SmartAC ac = (SmartAC) smartHome.findDevice("Smart AC");
        System.out.print("Enter temperature (16-30): ");
        ac.adjust(Integer.parseInt(scanner.nextLine()));
        ac.displayDetails();
    }

    private void manageTV() {
        SmartTV tv = (SmartTV) smartHome.findDevice("Smart TV");
        System.out.print("Enter volume (0-100): ");
        tv.setVolume(Integer.parseInt(scanner.nextLine()));
        System.out.print("Enter channel: ");
        tv.changeChannel(Integer.parseInt(scanner.nextLine()));
        tv.displayDetails();
    }

    private void manageRefrigerator() {
        SmartRefrigerator fridge = (SmartRefrigerator) smartHome.findDevice("Refrigerator");
        System.out.print("Enter temperature (-10 to 10): ");
        fridge.adjust(Integer.parseInt(scanner.nextLine()));
        fridge.displayDetails();
    }

    private void manageCCTV() {
        CCTVCamera camera = (CCTVCamera) smartHome.findDevice("CCTV Camera");
        System.out.println("1. Turn ON CCTV  2. Start Recording  3. Stop Recording");
        System.out.print("Choose: ");
        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1: camera.turnOn(); break;
            case 2: camera.startRecording(); break;
            case 3: camera.stopRecording(); break;
            default: System.out.println("Invalid choice.");
        }
    }

    private void multipleOperations() {
        System.out.println("\n1. Turn ON Light, Fan and AC");
        System.out.println("2. Turn ON TV, Refrigerator and CCTV");
        System.out.print("Choose operation: ");
        int choice = Integer.parseInt(scanner.nextLine());

        SmartDevice first = null;
        SmartDevice second = null;
        SmartDevice third = null;

        switch (choice) {
            case 1:
                first = smartHome.findDevice("Smart Light");
                second = smartHome.findDevice("Smart Fan");
                third = smartHome.findDevice("Smart AC");
                break;
            case 2:
                first = smartHome.findDevice("Smart TV");
                second = smartHome.findDevice("Refrigerator");
                third = smartHome.findDevice("CCTV Camera");
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        final SmartDevice deviceOne = first;
        final SmartDevice deviceTwo = second;
        final SmartDevice deviceThree = third;

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                deviceOne.turnOn();
            }
        });
        Thread t2 = new Thread(new Runnable() {
            public void run() {
                deviceTwo.turnOn();
            }
        });
        Thread t3 = new Thread(new Runnable() {
            public void run() {
                deviceThree.turnOn();
            }
        });

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            System.out.println("All three operations completed.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Operations interrupted.");
        }
    }
}
