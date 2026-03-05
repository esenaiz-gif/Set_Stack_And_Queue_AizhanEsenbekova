import java.util.HashSet;
import java.util.Scanner;

public class task3_SetSizeAndEmptiness {
    public static void main(String[] args) {

        HashSet<Integer> numbersSet = new HashSet<>();
        Scanner input = new Scanner(System.in);

        System.out.print("How many numbers? ");
        int n = input.nextInt();

        for (int i = 0; i < n; i++) {
            int num = input.nextInt();
            numbersSet.add(num);
        }

        System.out.println("Set size: " + numbersSet.size());

        numbersSet.clear();

        System.out.println("Is set empty? " + numbersSet.isEmpty());
    }
}
