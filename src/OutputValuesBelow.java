import java.util.Scanner;

public class OutputValuesBelow {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] userValues = new int[20];   // List of integers from input
        int numElements;
        int i;
        int below;

        numElements = scanner.nextInt();

        for  (i = 0; i < numElements; i++) {
            userValues[i] = scanner.nextInt();
        }

        below = scanner.nextInt();

        for  (i = 0; i < numElements; ++i) {
            if (userValues[i] < below) {
                System.out.print(userValues[i] + " ");
            }
        }System.out.println();
    }
}
