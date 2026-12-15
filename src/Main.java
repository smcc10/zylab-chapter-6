import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        int[] userValues = new int[10];
        int i;
        int minVal = userValues[0];
        int maxVal = userValues[0];
        int sumVals = 0;
        int inputVal;
        double avgVal;

        for (i = 0; i < 10; ++i) {
            userValues[i] = scnr.nextInt();
        }


        for (i = 0; i < 10; ++i) {
            inputVal = userValues[i];

            if (i == 0) {
                minVal = inputVal;
                maxVal = inputVal;
            }

            if (inputVal < minVal) {
                minVal = inputVal;
            }

            if (inputVal > maxVal) {
                maxVal = inputVal;
            }
            sumVals += inputVal;
        }
        avgVal = sumVals / 10.0;
        System.out.println(minVal + " " + maxVal + " " + avgVal);
    }
}
