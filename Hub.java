import java.util.ArrayList;

public class Hub {
    private ArrayList<SmartDevice> Devices;
    private ArrayList<String> supportedVersions;


    public Hub() {
      supportedVersions.add("1.0");
      supportedVersions.add("1.2");
    }

    public void addSmartDevice(SmartDevice aDevice) {

        if (supportedVersions.contains(aDevice.getFirmwareVersion())) {
            Devices.add(aDevice);
        }
        else {
            if (aDevice instanceof Reportable) 
                aDevice.addErrorLog("Hub: version mismatch.");
        }

  
    }
    /* Ev eşyalarını bu sınıfın içerisinden oluşturalım. */
}