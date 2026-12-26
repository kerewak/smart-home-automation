import java.util.ArrayList;

public abstract class SmartDevice {
    private String deviceId;
    private String deviceName;
    private String deviceType;
    private String manufacturer;
    private String model;
    private String firmwareVersion;
    private String location;
    protected ArrayList<String> errorLogs;
    /*private ArrayList<Set> sets;*/
    private boolean isActive;
    protected float unitEnergy;


    public SmartDevice(String deviceId, String deviceName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        firmwareVersion = "1.0";
        /* Her cihaz operate edilirken ortaya çıkan hataları bu array içerisine gönderecek. */
        errorLogs = new ArrayList<String>();
        /*sets = new ArrayList<Set>();*/
        setActive(false);
    }


    public String getDeviceId() { return deviceId; }

    public String getDeviceName() { return deviceName; }
    public void rename(String newName) { deviceName = newName; }

    public String getDeviceType() {return deviceType;}

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public String getModel() { return model; }

    public String getFirmwareVersion() { return firmwareVersion; }
    public void updateFirmwareVersion(String newVersion) {firmwareVersion = newVersion;}

    public String getLocation() { return location; }



    public void assignToRoom (String room) { location = room; }

    public void updateFirmware(String version) { firmwareVersion = version; }

    public boolean connectToNetwork(String ssid) {
        /* ssid kontrolü */
        if (ssid.equals("dogru_ssid")) {
            return true;
        }
        else {
            String hata = "Bağlantı başarısız.";
            addErrorLog(hata);
            return false;
        }
        
    }   

    public void setActive(boolean active) { isActive = active; }

    public boolean isActive() { return isActive; }

    public final void disconnect() { setActive(false); }

    public void ping() {

    }

    public void addErrorLog(String error) {
        errorLogs.add(error);
    }

    /* Her cihaz kendi donanımına göre açılır. */
    public abstract void operate();

    /* Her cihazın kendi kapanış mesajı olur. */
    public abstract void onDisconnect();

    /* Her cihaz açılışta kendi donanım testini yapar. */
    public abstract boolean diagnose();


    /* set oluştur, bu seti temp'e gönderebilsin. */
 /* public Set makeSet(String type, String label, float value) {
        Set set = new Set(type, label, value);
        return set;
    }*/

}

/* Controllable: Cihaza sistemden emir verilebilmesi */
/* Reportable cihazın sisteme bilgi verebilmesi. */