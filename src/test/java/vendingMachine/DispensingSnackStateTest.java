package vendingMachine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DispensingSnackStateTest {

    private VendingMachine machine;

    @BeforeEach
    void setUp() {
        machine = new VendingMachine();

        machine.addSnack(new Snack("Coke", 2.00, 5));
        machine.addSnack(new Snack("Pepsi", 2.00, 5));
        machine.addSnack(new Snack("Cheetos", 2.50, 5));
        machine.addSnack(new Snack("Doritos", 2.50, 5));
        machine.addSnack(new Snack("KitKat", 1.50, 5));
        machine.addSnack(new Snack("Snickers", 1.50, 1));

        SnackDispenseHandler coke = new CokeDispenseHandler();
        SnackDispenseHandler pepsi = new PepsiDispenseHandler();
        SnackDispenseHandler cheetos = new CheetosDispenseHandler();
        SnackDispenseHandler doritos = new DoritosDispenseHandler();
        SnackDispenseHandler kitKat = new KitKatDispenseHandler();
        SnackDispenseHandler snickers = new SnickersDispenseHandler();

        coke.setNextHandler(pepsi);
        pepsi.setNextHandler(cheetos);
        cheetos.setNextHandler(doritos);
        doritos.setNextHandler(kitKat);
        kitKat.setNextHandler(snickers);

        machine.setSnackDispenser(coke);
    }

    @Test
    void testSuccessfulPurchase() {
        machine.selectSnack("Coke");
        machine.insertMoney(2.00);

        assertEquals(4, machine.getSnack("Coke").getQuantity());
        assertEquals(0.00, machine.getLastReturnedMoney(), 0.001);
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }

    @Test
    void testReturnChange() {
        machine.selectSnack("Coke");
        machine.insertMoney(5.00);

        assertEquals(4, machine.getSnack("Coke").getQuantity());
        assertEquals(3.00, machine.getLastReturnedMoney(), 0.001);
    }

    @Test
    void testPurchaseWithMultiplePayments() {
        machine.selectSnack("Doritos");

        machine.insertMoney(1.00);

        assertInstanceOf(
                WaitingForMoneyState.class,
                machine.getCurrentState()
        );

        machine.insertMoney(1.50);

        assertEquals(4, machine.getSnack("Doritos").getQuantity());
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }

    @Test
    void testSnickersRunsOutOfStock() {
        machine.selectSnack("Snickers");
        machine.insertMoney(1.50);

        assertEquals(0, machine.getSnack("Snickers").getQuantity());
        assertFalse(machine.getSnack("Snickers").isAvailable());
    }

    @Test
    void testRefundForOutOfStockSnack() {
        machine.selectSnack("Snickers");
        machine.insertMoney(1.50);

        machine.selectSnack("Snickers");
        machine.insertMoney(2.00);

        assertEquals(0, machine.getSnack("Snickers").getQuantity());
        assertEquals(2.00, machine.getLastReturnedMoney(), 0.001);
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }

    @Test
    void testTransactionReset() {
        machine.selectSnack("Pepsi");
        machine.insertMoney(2.00);

        assertNull(machine.getSelectedSnack());
        assertEquals(0.00, machine.getInsertedMoney(), 0.001);
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }

    @Test
    void testMultipleTransactions() {
        machine.selectSnack("Coke");
        machine.insertMoney(2.00);

        machine.selectSnack("KitKat");
        machine.insertMoney(1.50);

        assertEquals(4, machine.getSnack("Coke").getQuantity());
        assertEquals(4, machine.getSnack("KitKat").getQuantity());
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }

    @Test
    void testRefundWhenNoHandlerConfigured() {
        machine.setSnackDispenser(null);

        machine.selectSnack("Coke");
        machine.insertMoney(2.00);

        assertEquals(5, machine.getSnack("Coke").getQuantity());
        assertEquals(2.00, machine.getLastReturnedMoney(), 0.001);
        assertInstanceOf(IdleState.class, machine.getCurrentState());
    }
}