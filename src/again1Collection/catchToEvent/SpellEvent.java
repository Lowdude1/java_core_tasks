package again1Collection.catchToEvent;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class SpellEvent {
    private int id;
    private String eventType;
    private String action;

    @Override
    public String toString() {
        return "ID: " + id + ", Тип: " + eventType + ", Описание: " + action;
    }
}
