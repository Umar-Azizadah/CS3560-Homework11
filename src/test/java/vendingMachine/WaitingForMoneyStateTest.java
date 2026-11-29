package vendingMachine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WaitingForMoneyStateTest {

    public VendingMachine machine;

    @BeforeEach
    void setup() {
        machine = new VendingMachine();

        machine.addSnack(new Snack("Coke", 2.00, 5));
        machine.addSnack(new Snack("Pepsi", 2.00, 5));

        machine.selectSnack("Coke");
    }

    @Test
    void testInsufficientMoney() {
        machine.insertMoney(1.00);

        assertEquals(1.00, machine.getInsertedMoney(), 0.001);

        assertInstanceOf(WaitingForMoneyState.class, machine.getCurrentState());
    }

    @Test
    void testMultiplePayments() {
        machine.insertMoney(0.50);
        machine.insertMoney(1.00);

        assertEquals(1.50, machine.getInsertedMoney(), 0.001);

        assertInstanceOf(WaitingForMoneyState.class, machine.getCurrentState());
    }

    @Test
    void testNegativePayment() {
        machine.insertMoney(-1.00);

        assertEquals(0.00, machine.getInsertedMoney(), 0.001);
    }

    @Test
    void testZeroPayment() {
        machine.insertMoney(0.00);

        assertEquals(0.00, machine.getInsertedMoney(), 0.001);
    }

    @Test
    void testInvalidNumericalPayment() {
        machine.insertMoney(Double.NaN);
        machine.insertMoney(Double.POSITIVE_INFINITY);

        assertEquals(0.00, machine.getInsertedMoney(), 0.001);
    }

    @Test
    void testSelectAnotherSnack() {
        machine.selectSnack("Pepsi");

        assertEquals("Coke", machine.getSelectedSnack().getName());
    }

    @Test
    void testDispenseBeforeEnoughMoney() {
        machine.insertMoney(1.00);
        machine.dispenseSnack();

        assertEquals(5, machine.getSnack("Coke").getQuantity());

        assertInstanceOf(WaitingForMoneyState.class, machine.getCurrentState());
    }
}
