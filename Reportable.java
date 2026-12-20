public interface Reportable {

    public String reportStatus();

    public String reportEnergyData();

    public String reportErrorLogs();

    public String reportUpTime();

    /* Her cihaz kendi donanımına göre enerji tüketir. */
    public void calculateEnergyConsumption();

    /* Her cihazın anlık durumu farklı farklı olur. */
    public void generateTelemetryReport();
}
