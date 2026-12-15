import java.util.Scanner;

public class ContainsTheCharacter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] userArray = new String[scanner.nextInt()];
        String ch;
        int i;

        for (i = 0; i < userArray.length; i++) {
            userArray[i] = scanner.next();
        }

        ch = String.valueOf(scanner.next());

        for (i = 0; i < userArray.length; ++i) {
            if (userArray[i].contains(ch)) {
                System.out.println(userArray[i]);
            }

        }
    }
}
