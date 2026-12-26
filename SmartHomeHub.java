import java.util.ArrayList;

public class SmartHomeHub {
    private ArrayList<SmartDevice> Devices;
    private ArrayList<String> supportedVersions;


    public SmartHomeHub() {
        Devices = new ArrayList<SmartDevice>();
        supportedVersions = new ArrayList<String>();
        supportedVersions.add("1.0");
        supportedVersions.add("1.2");
    }

    public void addSmartDevice(SmartDevice aDevice) {

        if (supportedVersions.contains(aDevice.getFirmwareVersion())) {
            Devices.add(aDevice);
        }
        else {
            if (aDevice instanceof Reportable) 
                aDevice.addErrorLog("SmartHomeHub: version mismatch.");
        }
    }

    public void operateAllDevices() {
        for(SmartDevice device:Devices) {
            device.operate();
        }
    }
}