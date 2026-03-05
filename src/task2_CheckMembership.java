import java.util.HashSet;
import java.util.Scanner;


public class task2_CheckMembership {
    public static void main (String [] args){

        HashSet<String> AllowedUserNamesSet = new HashSet<>();
        AllowedUserNamesSet.add("Nina");

        Scanner input = new Scanner(System.in);
        String name = input.nextLine();

        String result = AllowedUserNamesSet.contains(name)
                ? "You're allowed"
                : "You are NOT allowed";

        System.out.println(result);

    }
}
