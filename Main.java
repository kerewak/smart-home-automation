public class Main {
    public static void main(String args[]) {

        SmartHomeHub smartHomeHub = new SmartHomeHub();
        
        SmartLight smartLight = new SmartLight("1", "Lamba");
        SmartThermostat smartThermostat = new SmartThermostat("2", "Termostat");
        SmartCurtain smartCurtain = new SmartCurtain("3", "Perde");

        smartHomeHub.addSmartDevice(smartLight);
        smartHomeHub.addSmartDevice(smartThermostat);
        smartHomeHub.addSmartDevice(smartCurtain);

        smartHomeHub.operateAllDevices();

        smartLight.assignToRoom("Mutfak");
        smartLight.setColor("Blue");
        smartLight.increase(5);

        smartThermostat.assignToRoom("Balkon");
        smartThermostat.increase(5);

        smartCurtain.assignToRoom("Salon");
        smartCurtain.decrease(75);

        System.out.println(smartLight.reportStatus());
        System.out.println(smartThermostat.reportStatus());

        System.out.println("Akıllı perde: %" + smartCurtain.getOpenness());

    }
}