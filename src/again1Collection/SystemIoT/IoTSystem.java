package again1Collection.SystemIoT;

public class IoTSystem {
    public static void main(String[] args) {
        SmartLight smartLight = new SmartLight(1L, "light");
        SmartThermostat smartThermostat = new SmartThermostat(1L, "thermostat");

        smartLight.performAction();
        smartThermostat.performAction();

        smartThermostat.setTemperature(24.1);
        smartThermostat.performAction();
    }
}
