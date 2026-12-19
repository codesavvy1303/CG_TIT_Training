import java.util.Scanner;

public class hotel_charges {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char room = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();

        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double baseRate = 0;
        if (room == 'S') {
            baseRate = 2500;
        }
        else if (room == 'D') {
            baseRate = 4000;
        }
        else if (room == 'U') {
            baseRate = 7000;
        }
        else {
            System.out.println("Invalid Room Type");
            return;
        }
        if (peak.equalsIgnoreCase("Yes")) {
            baseRate = baseRate + (baseRate * 0.25);
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            baseRate = baseRate + 500;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            baseRate = baseRate + 350;
        }

        double total = baseRate * nights;

        System.out.println("Nightly Rate : Rs " + String.format("%.2f", baseRate));
        System.out.println(nights + "-Night Total: Rs " + String.format("%.2f", total));

        sc.close();
    }
}
