import java.util.*;

public class task17_RemoveFirstLastOccurences {
    public static void main(String[] args) {
        ArrayDeque<String> deque = new ArrayDeque<>(
                Arrays.asList("a", "b", "c", "b", "a")
        );

        deque.removeFirstOccurrence("b");
        System.out.println(deque);

        deque.removeLastOccurrence("a");
        System.out.println(deque);
    }
}
