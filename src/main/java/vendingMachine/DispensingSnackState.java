package vendingMachine;

public class DispensingSnackState implements StateOfVendingMachine {

    private final VendingMachine machine;

    public DispensingSnackState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void selectSnack(String snackName) {
    }

    @Override
    public void insertMoney(double amount) {
    }

    @Override
    public void dispenseSnack() {
    }
}