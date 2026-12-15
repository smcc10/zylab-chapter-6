import java.util.Scanner;

public class MiddleItem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] userValues = new int[9];  // Set of data specified by the user
        int i = 0;
        int inputVal;

        inputVal = scanner.nextInt();

        while (inputVal >= 0 && i < 9) {
            userValues[i] = inputVal;
            i++;
            inputVal = scanner.nextInt();
        }

        if (inputVal >= 0) {
            System.out.println("Too many inputs");
        }
        else {
            System.out.println(userValues[i / 2]);
        }

    }
}