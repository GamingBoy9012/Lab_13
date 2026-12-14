package application;
import java.security.SecureRandom;
import java.util.HashSet;
import java.util.ArrayList;

public class LottoGenerator {

    public static ArrayList<Integer> generate() {
        SecureRandom random = new SecureRandom();
        HashSet<Integer> set = new HashSet<>();
        while (set.size() < 5) {
            set.add(random.nextInt(101));
        }
        return new ArrayList<>(set);
    }
}
