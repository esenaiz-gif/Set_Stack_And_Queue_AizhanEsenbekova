import java.util.HashSet;

public class task10_CaseInsensitiveUniqueWords {
    public static void main(String[] args) {
        String[] words = {"Apple", "apple", "APPLE", "Banana"};

        HashSet<String> unique = new HashSet<>();
        for (String word : words) {
            unique.add(word.toLowerCase());
        }

        System.out.println(unique);
    }
}
