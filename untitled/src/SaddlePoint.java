import java.util.Scanner;

import static java.util.Collections.min;

public class SaddlePoint {
    static void spotSaddlepoint(int[][] arr) {
        int rows = arr.length;
        int cols = arr[0].length;
        boolean found = false;
        for (int i = 0; i < rows; i++) {
            int min = arr[i][0];
            int cindex = 0;
            for (int j = 1; j < cols; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    cindex = j;
                }
            }
            boolean Max = true;
            for (int k = 0; k < rows; k++) {
                if (arr[k][cindex] > min) {
                    Max = false;
                    break;
                }
            }
            if (Max) {
                System.out.println("Saddle Point: " + min  + ",col" + (cindex + 1) + ")");
                found = true;
            }

        }
        if (!found) {
            System.out.println("No Saddle Found");
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] arr=new int[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                arr[i][j]=sc.nextInt();
        }
    }
        spotSaddlepoint(arr);
}}
