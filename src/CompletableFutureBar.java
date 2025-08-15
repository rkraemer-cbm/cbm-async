import java.util.Random;
import java.util.concurrent.CompletableFuture;

public class CompletableFutureBar {

    public static void main(String[] args) {

        CoffeeMachine coffeeMachine = new CoffeeMachine();

        System.out.println("The bar is open. Four customers simultaneously.");
        long startTime = System.currentTimeMillis();

        CompletableFuture<String> hannasCoffee = coffeeMachine.brewCoffeeAsync("Hanna");
        CompletableFuture<String> juliasCoffee = coffeeMachine.brewCoffeeAsync("Julia");
        CompletableFuture<String> liliesCoffee = coffeeMachine.brewCoffeeAsync("Lily");
        CompletableFuture<String> bensCoffee = coffeeMachine.brewCoffeeAsync("Ben");

        long orderTime = System.currentTimeMillis();
        System.out.println("All Orders  in " + (orderTime - startTime) + " ms placed!");

        hannasCoffee.thenAccept(result -> System.out.println(result));
        juliasCoffee.thenAccept(result -> System.out.println(result));
        liliesCoffee.thenAccept(result -> System.out.println(result));
        bensCoffee.thenAccept(result -> System.out.println(result));

        CompletableFuture.allOf(hannasCoffee, bensCoffee, juliasCoffee, liliesCoffee).join();

        long endTime = System.currentTimeMillis();
        System.out.println("All Orders are finished. duration: " + (endTime - startTime) + " ms");

    }
}
