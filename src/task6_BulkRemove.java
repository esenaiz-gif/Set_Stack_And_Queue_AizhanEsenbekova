import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;

public class task6_BulkRemove {
    public static void main (String [] args){
        HashSet <String> a = new HashSet (Arrays.asList("The Marias", "Beabadoobee", "Sade", "Alex G", "Fairuz"));
        HashSet <String> b = new HashSet (Arrays.asList("Jorja Smith", "RUDE", "Arctic Monkeys", "Sade", "Fairuz"));

        b.removeAll(a);

        System.out.println(b);
    };

}