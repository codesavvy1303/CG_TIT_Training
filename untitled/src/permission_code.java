import java.util.Scanner;
public class permission_code {
    static void checkPermission(int code) {

        String view, edit, delete;

        if ((code & 1) != 0) {
            view = "Yes";
        } else {
            view = "No";
        }

        if ((code & 2) != 0) {
            edit = "Yes";
        } else {
            edit = "No";
        }

        if ((code & 4) != 0) {
            delete = "Yes";
        } else {
            delete = "No";
        }

        System.out.println("Code " + code +
                " -> View: " + view +
                " | Edit: " + edit +
                " | Delete: " + delete);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();

        checkPermission(code);
    }
}
