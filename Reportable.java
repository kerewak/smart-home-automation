public interface Reportable {

    /* Her cihazın anlık durumu farklı farklı olur. */
    public String reportStatus();

    /* Her cihaz kendi donanımına göre enerji tüketir. */
    public String reportEnergyData();

    public String reportErrorLogs();

    public String reportUpTime();

}
