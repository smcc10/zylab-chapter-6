import java.util.Scanner;

public class ElementsInRange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] userValues = new int[20];
        int upperBound;
        int lowerBound;
        int numElements;
        int i;

        numElements = scanner.nextInt();

        for  (i = 0; i < numElements; i++) {
            userValues[i] = scanner.nextInt();
        }

        lowerBound = scanner.nextInt();
        upperBound = scanner.nextInt();

        for (i = 0; i < numElements; i++) {
            if (userValues[i] >= lowerBound && userValues[i] <= upperBound) {
                System.out.print(userValues[i] + " ");
            }
        }System.out.println();
    }
}
