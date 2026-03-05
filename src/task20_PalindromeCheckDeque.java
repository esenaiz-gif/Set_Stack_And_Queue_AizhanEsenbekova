import java.util.*;

public class task20_PalindromeCheckDeque {
    public static void main(String[] args) {
        String word = "level";
        ArrayDeque<Character> deque = new ArrayDeque<>();

        for (char c : word.toCharArray()) {
            deque.add(c);
        }

        boolean isPalindrome = true;

        while (deque.size() > 1) {
            if (deque.pollFirst() != deque.pollLast()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println(isPalindrome);
    }
}
