import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

record ProductInfo(String productId, String name, double price) {}
record Inventory(String productId, int stockLevel) {}
record Reviews(String productId, double averageRating, List<String> topReviews) {}
record ProductPage(ProductInfo info, Inventory inventory, Reviews reviews) {}

public class ProductAggregatorService {

    private final ExecutorService executor = Executors.newFixedThreadPool(10);

    public ProductPage getProductPageDetails(String productId) {

        System.out.println("Starte das Laden der Produktdetails für ID: " + productId);
        long startTime = System.currentTimeMillis();

        CompletableFuture<ProductInfo> infoFuture = getProductInfo(productId);
        CompletableFuture<Inventory> inventoryFuture = getInventory(productId);
        CompletableFuture<Reviews> reviewsFuture = getReviews(productId);

        CompletableFuture.allOf(infoFuture, inventoryFuture, reviewsFuture).join();
        System.out.println("Alle Daten-Quellen haben geantwortet.");

        try {

            ProductInfo info = infoFuture.get();
            Inventory inventory = inventoryFuture.get();
            Reviews reviews = reviewsFuture.get();

            long endTime = System.currentTimeMillis();
            System.out.println("Daten erfolgreich in " + (endTime - startTime) + "ms kombiniert.");

            return new ProductPage(info, inventory, reviews);

        } catch (Exception e) {
            throw new RuntimeException("Konnte Produktdetails nicht laden", e);
        }
    }

    private CompletableFuture<ProductInfo> getProductInfo(String productId) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Frage Produkt-Infos an...");
            sleep(100); // Simuliert Netzwerk-Latenz
            return new ProductInfo(productId, "Super-Widget", 99.99);
        }, executor);
    }

    private CompletableFuture<Inventory> getInventory(String productId) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Frage Inventar an...");
            sleep(50); // Simuliert Netzwerk-Latenz
            return new Inventory(productId, 42);
        }, executor);
    }

    private CompletableFuture<Reviews> getReviews(String productId) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Frage Bewertungen an...");
            sleep(150); // Simuliert Netzwerk-Latenz
            return new Reviews(productId, 4.8, List.of("Exzellent!", "Kaufe ich wieder!"));
        }, executor);
    }

    private void sleep(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        ProductAggregatorService service = new ProductAggregatorService();
        ProductPage page = service.getProductPageDetails("prod-123");
        System.out.println("\n--- Finale Produktdaten ---");
        System.out.println(page);
    }
}