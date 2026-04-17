package again1Collection.catchToEvent;

public class Main {

    public static void main(String[] args) {
        HogwartsSpells hogwartsSpells = new HogwartsSpells();

        hogwartsSpells.addSpellEvent("Защита", "Защищает от магии");
        hogwartsSpells.addSpellEvent("Нападение", "Поражает врага атакой большого радиуса");
        hogwartsSpells.addSpellEvent("Защита", "Защита от физических атак");

        hogwartsSpells.deleteSpellEvent(2);

        hogwartsSpells.printAllSpellEvents();

    }
}
