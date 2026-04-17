package again1Collection.SystemIoT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@AllArgsConstructor
@Data
public class IoTDevice {
    private final Long id;
    @NonNull
    private String name;

    public void performAction() {
        System.out.println("Performing action for device: " + name);
    }
}
