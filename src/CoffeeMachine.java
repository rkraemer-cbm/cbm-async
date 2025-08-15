import java.util.concurrent.CompletableFuture;

public class CoffeeMachine {

    public void brewCoffee(String customerName) {

        System.out.println("Welcome to Sync coffee " + customerName);
        System.out.println("We are brewing your coffee " + customerName);

        try {
            Thread.sleep(RandomGenerator.getRandomTime());
        }catch (Exception ex){
            ex.printStackTrace();
        }
        System.out.println("Your coffee has been brewed. Enjoy, " + customerName);
    }

    public CompletableFuture<String> brewCoffeeAsync(String customerName) {
        System.out.println("Order for " + customerName + " is placed");
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Coffee for " +  customerName + " will be prepared");
            try {
                Thread.sleep(RandomGenerator.getRandomTime());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return customerName + " coffee is ready and served";
        });
    }


}
