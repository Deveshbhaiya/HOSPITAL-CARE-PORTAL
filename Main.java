import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HospitalCarePortal portal = new HospitalCarePortal(sc);

        portal.run();

        sc.close();
    }
}
