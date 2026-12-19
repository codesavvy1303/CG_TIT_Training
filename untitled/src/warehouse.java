import java.util.Scanner;
public class warehouse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();
        double width = Math.min(x2, x4) - Math.max(x1, x3);
        double height = Math.min(y2, y4) - Math.max(y1, y3);
        if (width > 0 && height > 0) {

            double area = width * height;

            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: " + area + " sq.m");

        } else {

            System.out.println("Zones Overlap: No");
            System.out.println("Overlap Area: 0 sq.m");
        }
    }
}
