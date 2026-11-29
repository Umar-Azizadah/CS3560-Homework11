package vendingMachine;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {

    private StateOfVendingMachine currentState;
    private final Map<String, Snack> snacks;
    private Snack selectedSnack;
    private double insertedMoney;
    private SnackDispenseHandler snackDispenser;
    private double lastReturnedMoney;

    public VendingMachine() {
        snacks = new HashMap<>();
        currentState = new IdleState(this);
        insertedMoney = 0;
    }

    public void addSnack(Snack snack) {
        snacks.put(snack.getName(), snack);
    }

    public Snack getSnack(String snackName) {
        return snacks.get(snackName);
    }

    public StateOfVendingMachine getCurrentState() {
        return currentState;
    }

    public void setState(StateOfVendingMachine state) {
        currentState = state;
    }

    public Snack getSelectedSnack() {
        return selectedSnack;
    }

    public void setSelectedSnack(Snack snack) {
        selectedSnack = snack;
        lastReturnedMoney = 0;
    }

    public double getInsertedMoney() {
        return insertedMoney;
    }

    public void addMoney(double amount) {
        insertedMoney += amount;
    }

    public void resetTransaction() {
        selectedSnack = null;
        insertedMoney = 0;
        currentState = new IdleState(this);
    }

    public void selectSnack(String snackName) {
        currentState.selectSnack(snackName);
    }

    public void insertMoney(double amount) {
        currentState.insertMoney(amount);
    }

    public void dispenseSnack() {
        currentState.dispenseSnack();
    }

    public void setSnackDispenser(SnackDispenseHandler snackDispenser) {
        this.snackDispenser = snackDispenser;
    }

    public SnackDispenseHandler getSnackDispenser() {
        return snackDispenser;
    }

    public double getLastReturnedMoney() {
        return lastReturnedMoney;
    }

    public void returnMoney(double amount) {
        lastReturnedMoney = amount;

        if (amount > 0) {
            System.out.printf("Money returned: $%.2f%n", amount);
        }
    }
}