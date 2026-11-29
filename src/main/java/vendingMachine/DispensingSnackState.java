package vendingMachine;

public class DispensingSnackState implements StateOfVendingMachine {

    private final VendingMachine machine;

    public DispensingSnackState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void selectSnack(String snackName) {
        System.out.println("Please wait while your snack is dispensing.");
    }

    @Override
    public void insertMoney(double amount) {
        System.out.println("Payment has already been received.");
    }

    @Override
    public void dispenseSnack() {

        Snack snack = machine.getSelectedSnack();
        double amount = machine.getInsertedMoney();

        SnackDispenseHandler handler = machine.getSnackDispenser();

        boolean success = handler != null
                && handler.dispense(snack, amount);

        if (success) {
            System.out.println("Dispensed: " + snack.getName());

            double change = amount - snack.getPrice();
            machine.returnMoney(change);

        } else {
            System.out.println("Unable to dispense snack.");

            machine.returnMoney(amount);
        }

        machine.resetTransaction();
    }
}