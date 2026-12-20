
public abstract class SmartDevice {
    private String deviceId;
    private String deviceName;
    private String manufacturer;
    private String model;
    private String firmwareVersion;
    private String location;


    public SmartDevice(String deviceId, String deviceName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
    }

    public String getDeviceId() { return deviceId; }

    public void rename(String newName) { deviceName = newName; }

    public void assignToRoom (String room) { this.location = room; }

    public void updateFirmware(String version) { firmwareVersion = version; }

    public void connectToNetwork(String ssid) {

    }

    public void disconnect() {

    }

    public void ping() {

    }

    /* Her cihaz kendi donanımına göre açılır. */
    public abstract void operate();

    /* Her cihaz açılışta kendi donanım testini yapar. */
    public abstract boolean diagnose();

    public abstract String getDeviceType();

}

/* Controllable: Cihaza sistemden emir verilebilmesi */
/* Reportable cihazın sisteme bilgi verebilmesi. */