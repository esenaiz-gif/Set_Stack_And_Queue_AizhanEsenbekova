import java.util.*;

public class task14_OfferFirstAndLastReturnValue {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        System.out.println(deque.offerFirst(10));
        System.out.println(deque.offerLast(20));

        System.out.println(deque);
    }
}
