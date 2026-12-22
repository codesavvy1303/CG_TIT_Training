import java.util.Scanner;
public class change_owed {
    public static void main(String[] args) {
    int paid_amnt = 2000;
    int fare = 637;
    int change = paid_amnt - fare;
    int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
    for(int i = 0;i<denominations.length;i++){
        int count = change / denominations[i];
        if (count > 0) {
            System.out.print(denominations[i]  + count );
        }

        change = change % denominations[i];
    }
    }
}
