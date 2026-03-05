import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;

public class task5_BulkAdd {
    public static void main (String [] args){
        HashSet <Integer> numSet1 = new HashSet (Arrays.asList(11, 33, 55, 77, 99));
        HashSet <Integer> numSet2 = new HashSet (Arrays.asList(22, 44, 66, 88, 1010));

        numSet1.addAll(numSet2);

        System.out.println(numSet1);
    }
}