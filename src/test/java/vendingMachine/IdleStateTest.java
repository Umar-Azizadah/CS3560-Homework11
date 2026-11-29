package vendingMachine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class IdleStateTest {

    private VendingMachine machine;

    @BeforeEach
    void setUp() {
        machine = new VendingMachine();
        machine.addSnack(new Snack("Coke", 2.00, 5));
    }

    @Test
    void testInitialState() {
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }

    @Test
    void testSelectValidSnack() {
        machine.selectSnack("Coke");

        assertNotNull(machine.getSelectedSnack());
        assertEquals("Coke", machine.getSelectedSnack().getName());

        assertInstanceOf(
                WaitingForMoneyState.class,
                machine.getCurrentState()
        );
    }

    @Test
    void testSelectInvalidSnack() {
        machine.selectSnack("Invalid");

        assertNull(machine.getSelectedSnack());
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }

    @Test
    void testInsertMoneyWhileIdle() {
        machine.insertMoney(2.00);

        assertEquals(0.00, machine.getInsertedMoney(), 0.001);
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }

    @Test
    void testDispenseWhileIdle() {
        machine.dispenseSnack();

        assertEquals(5, machine.getSnack("Coke").getQuantity());
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }
}