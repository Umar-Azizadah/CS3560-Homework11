package vendingMachine;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SnackTest {

    @Test
    void testSnackCreation() {
        Snack snack = new Snack("Coke", 2.00, 5);

        assertEquals("Coke", snack.getName());
        assertEquals(2.00, snack.getPrice(), 0.001);
        assertEquals(5,snack.getQuantity());
    }

    @Test
    void testSnackIsAvailable() {
        Snack snack = new Snack("Pepsi", 2.00,3);
        assertTrue(snack.isAvailable());

    }

    @Test
    void testSnackIsUnavailable() {
        Snack snack = new Snack("KitKat", 1.50, 0);
        assertFalse(snack.isAvailable());
    }

    @Test
    void testDispenseSnack() {
        Snack snack = new Snack("Doritos", 2.50, 3);
        assertTrue(snack.dispense());
        assertEquals(2, snack.getQuantity());
    }
    @Test
    void testDispenseOutOfStockSnack() {
        Snack snack = new Snack("Cheetos", 2.50, 0);

        assertFalse(snack.dispense());
        assertEquals(0, snack.getQuantity());
    }

    @Test
    void testSnickersRunsOutOfStock() {
        Snack snack = new Snack("Snickers", 1.50, 1);

        assertTrue(snack.dispense());
        assertEquals(0, snack.getQuantity());
        assertFalse(snack.isAvailable());

        assertFalse(snack.dispense());
        assertEquals(0, snack.getQuantity());
    }
}
