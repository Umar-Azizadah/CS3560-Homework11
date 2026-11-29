package vendingMachine;

public class Driver {

    public static void main(String[] args) {

        VendingMachine machine = new VendingMachine();

        // Add snacks to the vending machine
        machine.addSnack(new Snack("Coke", 2.00, 5));
        machine.addSnack(new Snack("Pepsi", 2.00, 5));
        machine.addSnack(new Snack("Cheetos", 2.50, 5));
        machine.addSnack(new Snack("Doritos", 2.50, 5));
        machine.addSnack(new Snack("KitKat", 1.50, 5));
        machine.addSnack(new Snack("Snickers", 1.50, 1));

        // Create snack handlers
        SnackDispenseHandler coke = new CokeDispenseHandler();
        SnackDispenseHandler pepsi = new PepsiDispenseHandler();
        SnackDispenseHandler cheetos = new CheetosDispenseHandler();
        SnackDispenseHandler doritos = new DoritosDispenseHandler();
        SnackDispenseHandler kitKat = new KitKatDispenseHandler();
        SnackDispenseHandler snickers = new SnickersDispenseHandler();

        // Connect the Chain of Responsibility
        coke.setNextHandler(pepsi);
        pepsi.setNextHandler(cheetos);
        cheetos.setNextHandler(doritos);
        doritos.setNextHandler(kitKat);
        kitKat.setNextHandler(snickers);

        machine.setSnackDispenser(coke);

        System.out.println("\nPurchase Coke");
        machine.selectSnack("Coke");
        machine.insertMoney(2.00);

        System.out.println("\nPurchase Pepsi");
        machine.selectSnack("Pepsi");
        machine.insertMoney(3.00);

        System.out.println("\nPurchase Cheetos");
        machine.selectSnack("Cheetos");
        machine.insertMoney(1.00);
        machine.insertMoney(1.50);

        System.out.println("\nPurchase Doritos");
        machine.selectSnack("Doritos");
        machine.insertMoney(2.50);

        System.out.println("\nPurchase KitKat");
        machine.selectSnack("KitKat");
        machine.insertMoney(1.50);

        System.out.println("\nPurchase Snickers");
        machine.selectSnack("Snickers");
        machine.insertMoney(1.50);

        System.out.println("Snickers remaining: " +
                machine.getSnack("Snickers").getQuantity());

        System.out.println("\nPurchase Out-of-Stock Snickers");
        machine.selectSnack("Snickers");
        machine.insertMoney(2.00);

        System.out.println("\nInvalid Snack Selection");
        machine.selectSnack("Twix");

        System.out.println("\nInsert Money Without Selection");
        machine.insertMoney(2.00);

        // Display final inventory
        System.out.println("\nFinal Inventory");

        String[] snackNames = {
                "Coke", "Pepsi", "Cheetos",
                "Doritos", "KitKat", "Snickers"
        };

        for (String name : snackNames) {
            System.out.println(name + ": " +
                    machine.getSnack(name).getQuantity());
        }
    }
}