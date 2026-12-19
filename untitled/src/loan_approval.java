import java.util.Scanner;
public class loan_approval {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int creditScore = sc.nextInt();
        double income = sc.nextDouble();
        double debtRatio = sc.nextDouble();

        if (creditScore < 600) {
            System.out.println("Loan Decision: rejected");
        }
        else if (creditScore >= 750 && debtRatio <= 40) {
            System.out.println("Loan Decision: Approved (Prime 9.0%)");
        }
        else if (creditScore >= 600 && creditScore <= 749
                && debtRatio <= 35 && income >= 400000) {
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Loan Decision: Manual Review");
        }

        sc.close();
    }
    }

