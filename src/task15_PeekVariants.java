import java.util.*;

public class task15_PeekVariants {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.add(1);
        deque.add(2);
        deque.add(3);

        System.out.println(deque.peek());
        System.out.println(deque.peekFirst());
        System.out.println(deque.peekLast());

        deque.clear();

        System.out.println(deque.peek());      // null
        System.out.println(deque.peekFirst()); // null
        System.out.println(deque.peekLast());  // null
    }
}
