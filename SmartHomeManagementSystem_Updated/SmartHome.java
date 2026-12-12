import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;

public class SmartHome {
    private List<SmartDevice> devices = new ArrayList<SmartDevice>();
    private Set<String> deviceNames = new HashSet<String>();
    private Map<String, SmartDevice> deviceMap = new HashMap<String, SmartDevice>();

    public SmartHome() {
        addDevice(new SmartLight());
        addDevice(new SmartFan());
        addDevice(new SmartAC());
        addDevice(new SmartTV());
        addDevice(new SmartRefrigerator());
        addDevice(new CCTVCamera());
    }

    public void addDevice(SmartDevice device) {
        String name = device.getName().toLowerCase();
        if (deviceNames.contains(name)) {
            throw new IllegalArgumentException("Device already exists.");
        }
        devices.add(device);
        deviceNames.add(name);
        deviceMap.put(name, device);
    }

    public List<SmartDevice> getDevices() {
        return devices;
    }

    public SmartDevice findDevice(String name) {
        SmartDevice device = deviceMap.get(name.toLowerCase());
        if (device == null) {
            throw new IllegalArgumentException("Device not found.");
        }
        return device;
    }

    public void showAllStatus() {
        for (SmartDevice device : devices) {
            device.showStatus();
            device.displayDetails();
            System.out.println("----------------------");
        }
    }
}
