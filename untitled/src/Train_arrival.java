import java.util.Scanner;
public class Train_arrival {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Departure Time: ");
        int hour=sc.nextInt();
        int minute=sc.nextInt();
        int travelduration=sc.nextInt();
        int minutes=(hour*60)+minute;
        int totalminutes=minutes+travelduration;
        int days=totalminutes/1440;
        int remainingminutes=totalminutes%1440;
        int arrivalhour=remainingminutes/60;
        int arrivalminutes=remainingminutes%60;
        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                arrivalhour, arrivalminutes, days);


    }
}
