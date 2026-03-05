import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;

public class task7_RetainAll {
    public static void main (String [] args){
        HashSet <Integer> numSet1 = new HashSet (Arrays.asList(1, 2, 3, 4, 5, 6));
        HashSet <Integer> numSet2 = new HashSet (Arrays.asList(3, 40, 89, 22, 6, 30));

        numSet1.retainAll(numSet2);

        System.out.println(numSet1);
    }
}