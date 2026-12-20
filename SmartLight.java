import java.util.ArrayList;

public class SmartLight extends SmartDevice implements Controllable, Reportable{

    private String deviceType;
    private float brightness;
    private ArrayList<String> errorLogs;

    public SmartLight(String deviceId, String deviceName) {
        super(deviceId, deviceName);
        brightness = 0;
        errorLogs = new ArrayList<String>();
    }

    public void operate() {
        if(!diagnose()) {
            String hata = ("Donanım testi başarısız, işlem durduruldu.");
            System.out.println(hata);
            errorLogs.add(hata);
        }

        /* Cihaz aktif. */
        setActive(true);
        System.out.println("Akıllı lamba çalışıyor.");
    }


    public void onDisconnect() {
        System.out.println("Cihaz kapanıyor...");
        disconnect();
    }

    public float getBrightness() { return brightness; }

    public void decrease(float value) {
        if ((brightness + value) < 100) {
            brightness += value;
        }
        else {
            brightness = 100;
        }
        System.out.println("Parlaklık: " + getBrightness());
    }

    public void increase(float value) {
        if ((brightness - value) > 0) {
            brightness -= value;
        }
        else {
            brightness = 0;
        }
        System.out.println("Parlaklık: " + getBrightness());
    }  


    public boolean diagnose() {
        /* Donanım ve bellek kontrolü yap */
        return true;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void reboot() {

    }

    public String reportStatus() {
  /*    String status = ("ID:         " + getDeviceId() + "\n" +
                         "CİHAZ_İSMİ: " + getDeviceName() + "\n" +
                         "ÜRETİCİ:    " + getManufacturer() + "\n" +
                         "MODEL:      " + getModel()           + "\n" +
                         "SÜRÜM:      " + getFirmwareVersion() + "\n" +
                         "LOKASYON:   " + getLocation()        + "\n" +
                         ""); */

        String status = ("ID: " + getDeviceId() + " | " + getDeviceName() + " | " + "Durum: ");
        status += isActive() ? "Açık" : "Kapalı";
        status += " | " + "Parlaklık: " + getBrightness();
        return status;
    }

    public String reportEnergyData() {
        return "";
    }

    public String reportErrorLogs() {
        return "";
    }

    public String reportUpTime() {
        return "";
    }
}