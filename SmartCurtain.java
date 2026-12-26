
public class SmartCurtain extends SmartDevice implements Controllable{

    public int openness;
    public final int minOpenness;
    public final int maxOpenness;


    public SmartCurtain(String deviceId, String deviceName) {
        super(deviceId, deviceName);

        minOpenness = 0;
        maxOpenness = 100;

        openness = maxOpenness;
    }

    public void operate() {
        if(!diagnose()) {
            String hata = "Donanım testi başarısız, işlem durduruldu.";
            addErrorLog(hata);
        }

        setActive(true);
        System.out.println("Akıllı perde çalışıyor.");
    }

    public float getOpenness() { return openness; }


    public void onDisconnect() {
        System.out.println("Akıllı perde kapanıyor...");
        disconnect();
    }

    
    public void increase(float value) {
        if (isActive()) {
            if ((openness + value) < maxOpenness) {
                openness += value;
            }
            else {
                openness = maxOpenness;
            }
        }
    }


    public void decrease(float value) {
        if (isActive()) {
            if ((openness - value) > minOpenness) {
                openness -= value;
            }
            else {
                openness = minOpenness;
            }
        }
    }

    public boolean diagnose() { return true; }

    public void reboot() {
        onDisconnect();
        operate();
    }

}