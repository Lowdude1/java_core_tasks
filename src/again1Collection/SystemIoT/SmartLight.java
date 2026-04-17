package again1Collection.SystemIoT;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SmartLight extends IoTDevice {
    private boolean isOn;
    public SmartLight(Long id, String name) {
        super(id, name);
        this.isOn = false;
    }

    @Override
    public void performAction() {
        if (isOn) {
            System.out.println("Свет включён");
        }
        else {
            System.out.println("Свет выключен");
        }
    }
}
