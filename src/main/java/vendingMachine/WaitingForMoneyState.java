package vendingMachine;

public class WaitingForMoneyState implements StateOfVendingMachine {
    private final VendingMachine machine;

    public WaitingForMoneyState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void selectSnack(String snackName) {
        System.out.println("A snack has already been selected.");
    }

    @Override
    public void insertMoney(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println("Invalid amount.");
            return;
        }

        machine.addMoney(amount);

        System.out.printf("Inserted money: $%.2f%n",
                machine.getInsertedMoney());

        double price = machine.getSelectedSnack().getPrice();

        if (machine.getInsertedMoney() >= price) {
            machine.setState(new DispensingSnackState(machine));
            machine.dispenseSnack();
        } else {
            double remaining = price - machine.getInsertedMoney();

            System.out.printf("Additional money required: $%.2f%n",
                    remaining);
        }
    }

    @Override
    public void dispenseSnack() {
        System.out.println("Not enough money inserted.");
    }
}