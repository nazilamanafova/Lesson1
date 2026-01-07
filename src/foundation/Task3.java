package foundation;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Birinci tərəf");
        int a = scanner.nextInt();

        System.out.print("İkinci tərəf");
        int b = scanner.nextInt();

        System.out.print("Üçüncü tərəf");
        int c = scanner.nextInt();

        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Tərəflər müsbət olmalıdır");
        } else if (a + b > c && a + c > b && b + c > a) {

            if (a == b && b == c) {
                System.out.println("Bu üçbucaq bərabərtərəfli üçbucaqdır");
            } else if (a == b || a == c || b == c) {
                System.out.println("Bu üçbucaq bərabəryanlı üçbucaqdır");
            } else {
                System.out.println("Bu üçbucaq müxtəliftərəfli üçbucaqdır");
            }
        } else {
            System.out.println("Xəta: Bu tərəflərlə üçbucaq düzəldilə bilməz");
        }
    }
}