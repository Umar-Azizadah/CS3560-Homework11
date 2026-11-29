package vendingMachine;

public class IdleState implements StateOfVendingMachine{
    private final VendingMachine machine;

    public IdleState(VendingMachine machine) {
        this.machine = machine;
    }

    @Override
    public void selectSnack(String snackName) {
        Snack snack = machine.getSnack(snackName);

        if (snack == null) {
            System.out.println("Invalid snack selection");
            return;
        }

        machine.setSelectedSnack(snack);

        System.out.println("Selected" + snack.getName());
        System.out.printf("Price: $%.2f%n", snack.getPrice());

        machine.setState(new WaitingForMoneyState(machine));
    }

    @Override
    public void insertMoney(double amount) {
        System.out.println("Please select a snack first.");
    }

    @Override
    public void dispenseSnack() {
        System.out.println("Please select a snack first.");
    }

}
