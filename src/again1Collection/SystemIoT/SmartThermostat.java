package again1Collection.SystemIoT;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SmartThermostat extends IoTDevice{
    private double temperature;
    public SmartThermostat(Long id, String name) {
        super(id, name);
        this.temperature = 22.4;
    }

    @Override
    public void performAction() {
        System.out.println("Температура в данный момент: " + temperature);
    }
}
