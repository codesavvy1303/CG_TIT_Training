import java.util.Scanner;

public class angleBetweenhands {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int hour=sc.nextInt();
        int minute= sc.nextInt();
        double hourangle=(hour%12)*30+minute *0.5;
        double minuteangle=minute*6;

        double angle=Math.abs(hourangle-minuteangle);
        if(angle>180){
            angle=360-angle;
            angle=360-angle;

        }
        System.out.println(angle);

    }
}