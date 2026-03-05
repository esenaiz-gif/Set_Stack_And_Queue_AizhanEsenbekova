import java.util.*;

public class task18_IsEmptyAndSize {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        System.out.println(deque.size() + " " + deque.isEmpty());

        deque.add(10);
        System.out.println(deque.size() + " " + deque.isEmpty());

        deque.remove();
        System.out.println(deque.size() + " " + deque.isEmpty());
    }
}
