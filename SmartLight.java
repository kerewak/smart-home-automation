import java.util.ArrayList;

public class SmartLight extends SmartDevice implements Controllable, Reportable{

    private String deviceType;
    private float brightness;
    private ArrayList<String> colors;
    private String currentColor;

    public SmartLight(String deviceId, String deviceName) {
        super(deviceId, deviceName);
        brightness = 0;

        colors = new ArrayList<String>();
        colors.add("Yellow"); colors.add("White"); colors.add("Blue"); colors.add("Pink");
        setColor("Yellow");
    }

    public void operate() {
        if(!diagnose()) {
            String hata = ("Donanım testi başarısız, işlem durduruldu.");
            System.out.println(hata);
            addErrorLog(hata);
        }

        /* Cihaz aktif. */
        setActive(true);
        System.out.println("Akıllı lamba çalışıyor.");
    }

    
    public float getBrightness() { return brightness; }


    public void setColor(String color) {
        if (colors.contains(color) && !currentColor.equals(color)) {
            currentColor = color;
        }
    }


    public void onDisconnect() {
        System.out.println("Cihaz kapanıyor...");
        disconnect();
    }


    public void decrease(float value) {
        /* Cihaz açıksa artırma işlemi yapılabilir. */
        if (isActive()) {
            if ((brightness + value) < 100) {
                brightness += value;
            }
            else {
                brightness = 100;
            }
            System.out.println("Parlaklık: " + getBrightness());
        }
    }

    public void increase(float value) {
        /* Cihaz açıksa azaltma işlemi yapılabilir. */
        if (isActive()) {
            if ((brightness - value) > 0) {
                brightness -= value;
            }
            else {
                brightness = 0;
            }
            System.out.println("Parlaklık: " + getBrightness());
        }
    }  


    public boolean diagnose() {
        /* Donanım ve bellek kontrolü yap */
        return true;
    }

    public String getDeviceType() {
        return deviceType;
    }

    public void reboot() {
        /* Cihazın yeniden başlatılması. */
        onDisconnect();
        operate();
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