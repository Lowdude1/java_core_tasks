package again1Collection.interfaceOnSystem;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentTest implements TestScenario {
    private boolean paymentTest;

    public PaymentTest(boolean paymentTest) {
        this.paymentTest = paymentTest;
    }

    @Override
    public void runTest() {
        if (paymentTest) {
            System.out.println("Оплата прошла");
        }
        else {
            System.out.println("Оплата не прошла");
        }
    }
}
