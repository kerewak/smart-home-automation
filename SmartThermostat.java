

public class SmartThermostat extends SmartDevice implements Controllable, Reportable{

    private float heat;
    private final float maxHeat = 30;
    private final float minHeat = 16;


    public SmartThermostat(String deviceId, String deviceName) {
        super(deviceId, deviceName);
        heat = minHeat;

        unitEnergy = 1.3f;
    }

    public void operate() {
        if(!diagnose()) {
            String hata = "Donanım testi başarısız, işlem durduruldu.";
            addErrorLog(hata);
        }

        setActive(true);
        System.out.println("Akıllı termostat çalışıyor.");
    }


    public float getHeat() { return heat; }


    public void onDisconnect() {
        System.out.println("Akıllı termostat kapanıyor...");
        disconnect();
    }

    public void increase(float value) {
        if (isActive()) {
            if ((heat + value) < maxHeat) {
                heat += value;
            }
            else {
                heat = maxHeat;
            }
        }
    }

    public void decrease(float value) {
        if (isActive()) {
            if ((heat - value) > minHeat) {
                heat -= value;
            }
            else {
                heat = minHeat;
            }
        }
    }

    public boolean diagnose() {return true;}


    public void reboot() {
        onDisconnect();
        operate();
    }

    public String reportStatus() {
        String status = ("ID: " + getDeviceId() + " | " + getDeviceName() + " | " + "Durum: ");
        status += isActive() ? "Acık" : "Kapalı";
        status += " | " + "Sıcaklık: " + getHeat();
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
        return (unitEnergy * getHeat() / 10);
    }
}