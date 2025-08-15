public class SyncBar {

    public static void main(String[] args) {

        CoffeeMachine coffeeMachine = new CoffeeMachine();

        System.out.println("The bar is open. Four customers simultaneously.");
        long startTime = System.currentTimeMillis();

        coffeeMachine.brewCoffee("Hanna");
        coffeeMachine.brewCoffee("Julia");
        coffeeMachine.brewCoffee("Lily");
        coffeeMachine.brewCoffee("Ben");

        long endTime = System.currentTimeMillis();
        System.out.println("Total duration: " + (endTime - startTime) + " ms");

    }

}
