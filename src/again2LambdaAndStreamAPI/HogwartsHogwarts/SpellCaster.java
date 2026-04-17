package again2LambdaAndStreamAPI.HogwartsHogwarts;

public class SpellCaster {
    public void cast(String spellName, SpellAction action) {
        String result = action.execute(spellName);

        System.out.println("Результат: " + result);
    }
}
