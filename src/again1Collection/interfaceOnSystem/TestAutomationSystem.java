package again1Collection.interfaceOnSystem;

public class TestAutomationSystem {
    public static void main(String[] args) {
        TestScenario[] testScenarios = new TestScenario[3];
        testScenarios[0] = new LoginTest();
        testScenarios[2] = new ProductSearchTest(true);
        testScenarios[1] = new PaymentTest(true);

        for (TestScenario testScenario : testScenarios) {
            testScenario.runTest();
        }
    }
}
