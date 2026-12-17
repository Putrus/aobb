import java.util.Random;
import java.util.Scanner;

public class Agent2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String init = scanner.nextLine();

        while (true) {
            String input = scanner.nextLine();
            System.out.println(init + " " + input);
        }
    }
}
