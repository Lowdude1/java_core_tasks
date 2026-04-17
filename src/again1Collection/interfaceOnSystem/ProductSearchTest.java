package again1Collection.interfaceOnSystem;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductSearchTest implements TestScenario {
    private boolean searchTest;

    public ProductSearchTest(boolean searchTest) {
        this.searchTest = searchTest;
    }

    @Override
    public void runTest() {
        if (searchTest) {
            System.out.println("Продукт найден");
        }
        else {
            System.out.println("Продукт не найден");
        }
    }
}
