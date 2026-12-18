

import java.util.Scanner;

public class newdate{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Day: ");
        int day = sc.nextInt();

        System.out.print("Enter Month: ");
        int month = sc.nextInt();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        int daysInMonth;

        // Step 1: Check number of days in month

        if (month == 1 || month == 3 || month == 5 ||
                month == 7 || month == 8 || month == 10 ||
                month == 12) {

            daysInMonth = 31;

        }
        else if (month == 4 || month == 6 ||
                month == 9 || month == 11) {

            daysInMonth = 30;

        }
        else if (month == 2) {

            // Leap year condition

            if (year % 400 == 0 ||
                    (year % 4 == 0 && year % 100 != 0)) {

                daysInMonth = 29;

            } else {
                daysInMonth = 28;
            }

        }
        else {
            System.out.println("Invalid Month!");
            return;
        }

        // Step 2: Validate date

        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid Date!");
            return;
        }

        // Step 3: Calculate next date

        if (day < daysInMonth) {

            day++;

        }
        else {

            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }

        // Step 4: Print result

        System.out.printf("Next Date: %02d-%02d-%04d",
                day, month, year);

        sc.close();
    }
}
