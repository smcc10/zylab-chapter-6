import java.util.Arrays;
import java.util.Scanner;

public class TwoSmallest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] userValues = new int[20];
        int numElements;
        int i;
        int firstSmallest;
        int secondSmallest;

        numElements = scanner.nextInt();

        for  (i = 0; i < numElements; i++) {
            userValues[i] = scanner.nextInt();
        }

        firstSmallest = userValues[0];
        secondSmallest = userValues[1];

        if (firstSmallest > secondSmallest) {
            firstSmallest = userValues[1];
            secondSmallest = userValues[0];
        }

        for (i = 2; i < numElements; i++) {
            if (userValues[i] < firstSmallest) {
                secondSmallest = firstSmallest;
                firstSmallest = userValues[i];
            }
            else if (userValues[i] < secondSmallest) {
                secondSmallest = userValues[i];
            }
        }
        System.out.println(firstSmallest + " " + secondSmallest);
    }
}
