import java.util.HashSet;
import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;

public class task9_DuplicateWords {
    public static void main (String [] args) {

        String text = "Today we don't have lessons";

        HashSet <String> set = new HashSet <> (Arrays.asList(text.split("\\s+")));

        System.out.println(set);

    }
}