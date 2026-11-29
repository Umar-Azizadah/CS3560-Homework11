package vendingMachine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class SnackDispenseHandlerTest {

    private SnackDispenseHandler chain;

    @BeforeEach
    void setUp() {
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

        chain = coke;
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Coke", "Pepsi", "Cheetos",
            "Doritos", "KitKat", "Snickers"
    })
    void testDispenseEachSnack(String snackName) {
        Snack snack = new Snack(snackName, 2.00, 5);

        assertTrue(chain.dispense(snack, 2.00));
        assertEquals(4, snack.getQuantity());
    }

    @Test
    void testInsufficientMoney() {
        Snack snack = new Snack("Pepsi", 2.00, 5);

        assertFalse(chain.dispense(snack, 1.00));
        assertEquals(5, snack.getQuantity());
    }

    @Test
    void testOutOfStock() {
        Snack snack = new Snack("Doritos", 2.50, 0);

        assertFalse(chain.dispense(snack, 2.50));
        assertEquals(0, snack.getQuantity());
    }

    @Test
    void testUnsupportedSnack() {
        Snack snack = new Snack("Twix", 1.50, 5);

        assertFalse(chain.dispense(snack, 1.50));
        assertEquals(5, snack.getQuantity());
    }

    @Test
    void testOverpayment() {
        Snack snack = new Snack("KitKat", 1.50, 5);

        assertTrue(chain.dispense(snack, 3.00));
        assertEquals(4, snack.getQuantity());
    }

    @Test
    void testSnickersRunsOutOfStock() {
        Snack snack = new Snack("Snickers", 1.50, 1);

        assertTrue(chain.dispense(snack, 1.50));
        assertEquals(0, snack.getQuantity());

        assertFalse(chain.dispense(snack, 1.50));
        assertEquals(0, snack.getQuantity());
    }
}