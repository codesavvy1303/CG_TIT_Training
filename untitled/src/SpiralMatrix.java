
import java.util.Arrays;
import java.util.Scanner;

public class SpiralMatrix {

    static int[] Spiral(int[][] arr) {

        int n = arr.length;
        int rows = arr.length;
        int cols = arr[0].length;

        int[] result = new int[rows * cols];
        int k = 0;

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = cols - 1;

        while (top <= bottom && left <= right) {

            // Left to Right
            for (int i = left; i <= right; i++) {
                result[k++] = arr[top][i];
            }
            top++;

            // Top to Bottom
            for (int j = top; j <= bottom; j++) {
                result[k++] = arr[j][right];
            }
            right--;

            // Right to Left
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result[k++] = arr[bottom][i];
                }
                bottom--;
            }

            // Bottom to Top
            if (left <= right) {
                for (int j = bottom; j >= top; j--) {
                    result[k++] = arr[j][left];
                }
                left++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int[] ans = Spiral(arr);

        System.out.println(Arrays.toString(ans));
    }
}

