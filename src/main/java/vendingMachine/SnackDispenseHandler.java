package vendingMachine;

public abstract class SnackDispenseHandler {

    private SnackDispenseHandler nextHandler;

    public void setNextHandler(SnackDispenseHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    protected abstract String getSnackName();

    public boolean dispense(Snack snack, double amount) {

        if (snack.getName().equals(getSnackName())) {

            if (!snack.isAvailable()) {
                System.out.println(snack.getName() + " is out of stock.");
                return false;
            }

            if (amount < snack.getPrice()) {
                System.out.println("Insufficient money.");
                return false;
            }

            return snack.dispense();
        }

        if (nextHandler != null) {
            return nextHandler.dispense(snack, amount);
        }

        System.out.println("No handler found for " + snack.getName());
        return false;
    }
}