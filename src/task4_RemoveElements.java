import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;

public class task4_RemoveElements {
    public static void main (String [] args) {

        HashSet <String> namesSet = new HashSet <> (Arrays.asList("Lily", "Linara", "Leila", "Lizzy", "Lisa"));
        Scanner input = new Scanner (System.in);

        System.out.println("Set of names before removal: " + namesSet);

        namesSet.remove("Lily");

        System.out.println("Set of names after the removal: " + namesSet);
    }
}
