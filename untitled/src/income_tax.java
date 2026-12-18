import java.util.Scanner;

public class income_tax {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double income=sc.nextDouble();
        double basetax=0;
        if (income > 1200000) {

            basetax = 20000 + 50000 +
                    (income - 1200000) * 0.15;

        } else if (income > 700000) {

            basetax = 20000 +
                    (income - 700000) * 0.10;

        } else if (income > 300000) {

            basetax = (income - 300000) * 0.05;

        }
        double cess=0.04*basetax;
        double totalannualtax=basetax+cess;
        double nettakehomeincome=income-totalannualtax;
        System.out.println("basetax= "+basetax);
        System.out.println("cess= "+cess);
        System.out.println("totalannualtax= "+totalannualtax);
        System.out.println("nettakehomeincome= "+nettakehomeincome);

    }
}