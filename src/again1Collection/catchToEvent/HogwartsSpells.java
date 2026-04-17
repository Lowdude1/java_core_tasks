package again1Collection.catchToEvent;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HogwartsSpells {
    private Map<Integer, SpellEvent> spellById = new HashMap<>();
    private Map<String, List<SpellEvent>> spellsByType = new HashMap<>();

    private int currentId = 1;

    public void addSpellEvent(String eventType, String actionDescription) {
        int id = currentId++;

        SpellEvent spellEvent = new SpellEvent(id, eventType, actionDescription);

        if (spellById.containsKey(id)) {
            System.out.println("Такое заклинание уже существует!");
        }
        else {
            spellById.put(id, spellEvent);
        }

        if (spellsByType.containsKey(eventType)) {
            spellsByType.get(eventType).add(spellEvent);
        }
        else {
            List<SpellEvent> spellEvents = new ArrayList<>();
            spellEvents.add(spellEvent);

            spellsByType.put(eventType, spellEvents);
        }

        System.out.println("Добавлено заклинание: ID:" + id +
                ", Тип:" + eventType +
                ", Описание:" + actionDescription);
    }

    public String getSpellEventById(int id) {
        if (spellById.isEmpty()) {
            return "В мапе нет элементов!";
        }
        SpellEvent spell = spellById.get(id);

        if (spell == null) {
            return "Заклинания с ID: " + id + " не существует!";

        }
        return spell.toString();
    }

    public List<SpellEvent> getSpellEventsByType(String evenType) {
        return spellsByType.getOrDefault(evenType, new ArrayList<>());
    }

    public void deleteSpellEvent(int id) {
        SpellEvent spellEvent = spellById.remove(id);
        if (spellEvent != null) {
            List<SpellEvent> events = spellsByType.get(spellEvent.getEventType());
            if (events != null) {
                events.remove(spellEvent);
                System.out.println("Удалено заклинание " + spellEvent);
            }
        }
    }

    public void printAllSpellEvents() {
        for (Map.Entry<Integer, SpellEvent> entry : spellById.entrySet()) {
            System.out.println(entry.getValue());
        }
    }
}