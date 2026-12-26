import java.util.ArrayList;

public class SmartLight extends SmartDevice implements Controllable, Reportable {

    private float brightness;
    private final float minBrightness;
    private final float maxBrightness;
    private ArrayList<String> colors;
    private String currentColor;

    public SmartLight(String deviceId, String deviceName) {
        super(deviceId, deviceName);
        minBrightness = 0;
        maxBrightness = 10;

        brightness = minBrightness;

        colors = new ArrayList<String>();
        colors.add("Yellow"); colors.add("White"); colors.add("Blue"); colors.add("Pink");
        currentColor = "Yellow";

        unitEnergy = 1.2f;
    }

    public void operate() {
        if(!diagnose()) {
            String hata = ("Donanım testi başarısız, işlem durduruldu.");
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
            return;
        }
        addErrorLog("Unknown color: " + color);
    }


    public String getCurrentColor() { return currentColor; }


    public void onDisconnect() {
        System.out.println("Akıllı lamba kapanıyor...");
        disconnect();
    }


    public void increase(float value) {
        /* Cihaz açıksa artırma işlemi yapılabilir. */
        if (isActive()) {
            if ((brightness + value) < maxBrightness) {
                brightness += value;
            }
            else {
                brightness = maxBrightness;
            }
        }
    }

    public void decrease(float value) {
        /* Cihaz açıksa azaltma işlemi yapılabilir. */
        if (isActive()) {
            if ((brightness - value) > minBrightness) {
                brightness -= value;
            }
            else {
                brightness = minBrightness;
            }
        }
    }  


    public boolean diagnose() {
        /* Donanım ve bellek kontrolü yap */
        return true;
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
        status += " | " + "Anlık enerji tüketimi: " + reportInstantEnergy();
        return status;
    }

    public String reportErrorLogs() {
        String errors = "";
        for (String error:errorLogs) {
            errors += (error + "\n");
        }
        return errors;
    }


    public float reportInstantEnergy() {
        String currentColor = getCurrentColor();
        float  colorEnergy  = 1f;
             if (currentColor == "white" ) {colorEnergy = 1.9f;}
        else if (currentColor == "blue"  ) {colorEnergy = 1.8f;}
        else if (currentColor == "yellow") {colorEnergy = 1.7f;}
        else if (currentColor == "pink"  ) {colorEnergy = 1.6f;}

        return (unitEnergy * colorEnergy * 10);
    }
}