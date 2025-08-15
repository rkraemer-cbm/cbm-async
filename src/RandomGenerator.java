import java.util.Random;

public class RandomGenerator {

    private static int MIN = 1000;
    private static int MAX = 8000;

    static Random random = new Random();

    public static int getRandomTime() {
        return random.nextInt(MAX - MIN + 1) + MIN;
    }

}
