import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FutureAsyncBar {

    public static void main(String[] args) throws InterruptedException {

        CoffeeMachine coffeeMachine = new CoffeeMachine();

        System.out.println("The bar is open. Four customers simultaneously.");
        long startTime = System.currentTimeMillis();

        ExecutorService baristaTeam = Executors.newFixedThreadPool(4);

        baristaTeam.submit(() -> coffeeMachine.brewCoffee("Hanna"));
        baristaTeam.submit(() -> coffeeMachine.brewCoffee("Julia"));
        baristaTeam.submit(() -> coffeeMachine.brewCoffee("Lily"));
        baristaTeam.submit(() -> coffeeMachine.brewCoffee("Ben"));

        baristaTeam.shutdown();
        baristaTeam.awaitTermination(10, TimeUnit.SECONDS);

        long endTime = System.currentTimeMillis();
        System.out.println("Total duration: " + (endTime - startTime) + " ms");

    }

}
