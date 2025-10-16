import java.util.Arrays;

public class Main {
    private static int sum;

    public static void main(String[] args) {
//1 задание
        int[] inputArray1 = {20, 30, 10, 40, 50};
        System.out.println(Arrays.toString(inputArray1));
        int sum = 0;
        for (int i : inputArray1) {
            sum = sum + i;
        }
        int min = inputArray1[0];
        for (int j : inputArray1) {
            if (j < min) {
                min = j;
            }
        }
        int max = inputArray1[0];
        for (int k : inputArray1) {
            if (k > max) {
                max = k;
            }
        }
        int middleSum = sum / inputArray1.length;

        int[] outArray1 = {sum, min, max, middleSum};
        System.out.println(Arrays.toString(outArray1));
//2 задание
        float[] inputArray2 = {12000f, 10000f, 17000f, 15000f};
        float[] outputArray2 = new float[inputArray2.length];
        for (int i = 0; i < inputArray2.length; i++) {
            outputArray2[i] = inputArray2[i] * 1.13f;
        }
        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));
//3 задание
        int[] inputArray3 = {3000, 4000, 6000, 8000, 1000};
        boolean[] outputArrays3 = new boolean[5];
        for (int i = 0; i < inputArray3.length; i++) {
            if (inputArray3[i] > 5000) {
                outputArrays3[i] = true;
            } else {
            }
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArrays3));
//4 задание
        int[] inputArray4 = {898, 900, -312, 2, 68};
        boolean[] outputArray4 = new boolean[inputArray4.length];
        for (int i = 0; i < inputArray4.length; i++) {
            if (inputArray4[i] > 0) {
                outputArray4[i] = true;
            } else {
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(Arrays.toString(outputArray4));
//5 задание
        int[] inputArray5 = {1200, 1500, -100, 2300, 4100};
        char[] outputArrays5 = new char[inputArray5.length];
        for (int i = 0; i < inputArray5.length; i++) {
            if (inputArray5[i] > 0) {
                outputArrays5[i] = '+';
            } else {
                outputArrays5[i] = '-';
            }
        }
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArrays5));
    }
}