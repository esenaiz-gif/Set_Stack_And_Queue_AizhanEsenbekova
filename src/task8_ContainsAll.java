import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;

public class task8_ContainsAll {
    public static void main (String [] args) {
        HashSet <Integer> numSet1 = new HashSet <> ();
        HashSet <Integer> numSet2 = new HashSet <> ();
        int n = 5;
        Scanner input = new Scanner (System.in);

        System.out.println("Please enter numbers");

        for (int i = 0; i < n; i++){
            int numbersForSet1 = input.nextInt();
            numSet1.add(numbersForSet1);
        }

        System.out.println("Thanks! \n Now, Please enter numbers for the second set");

        for (int i = 0; i < n; i++){
            int numbersForSet2 = input.nextInt();
            numSet2.add(numbersForSet2);
        }

        if (numSet1.containsAll(numSet2)) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}