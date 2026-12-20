public class SmartLight extends SmartDevice implements Controllable{

    private String deviceType;
    public float brightness;

    public SmartLight(String deviceId, String deviceName) {
        super(deviceId, deviceName);
        brightness = 0;
    }

    public void operate() {
        if(!diagnose()) {
            System.out.println("Donanım testi başarısız, işlem durduruldu.");
        }

        System.out.println("Akıllı lamba çalışıyor.");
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
}