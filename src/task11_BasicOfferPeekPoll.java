import java.util.*;

public class task11_BasicOfferPeekPoll {
    public static void main(String[] args) {
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Peek: " + queue.peek());

        while (!queue.isEmpty()) {
            System.out.println("Polled: " + queue.poll());
        }
    }
}
