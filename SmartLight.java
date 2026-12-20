public class SmartLight extends SmartDevice implements Controllable{

    private String deviceType;

    public SmartLight(String deviceId, String deviceName) {
        super(deviceId, deviceName);
    }

    public void operate() {
        if(!diagnose()) {
            System.out.println("Donanım testi başarısız, işlem durduruldu.");
        }

        System.out.println("Akıllı lamba çalışıyor.");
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
}