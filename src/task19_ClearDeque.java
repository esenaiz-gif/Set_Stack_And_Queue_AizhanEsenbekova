import java.util.*;

public class task19_ClearDeque {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.add(1);
        deque.add(2);

        deque.clear();

        System.out.println(deque.peek()); // null
        System.out.println(deque.isEmpty()); // true
    }
}
