public interface Reportable {

    /* Her cihazın anlık durumu farklı farklı olur. */
    public String reportStatus();

    public String reportErrorLogs();

    public float reportInstantEnergy();

}
