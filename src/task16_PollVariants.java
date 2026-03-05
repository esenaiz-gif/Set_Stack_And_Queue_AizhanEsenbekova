import java.util.*;

public class task16_PollVariants {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>(Arrays.asList(1, 2, 3));

        while (!deque.isEmpty()) {
            System.out.println("poll(): " + deque.poll());
        }
    }
}
