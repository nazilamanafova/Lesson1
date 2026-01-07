package foundation;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Qiymət (0-100): ");
        int score = scanner.nextInt();

        if (score < 0 || score > 100) {
            System.out.println("Xəta: 0–100 aralığında olmalıdır!");
        } else if (score >= 90) {
            System.out.println("Sizin qiymətiniz: A");
        } else if (score >= 80) {
            System.out.println("Sizin qiymətiniz: B");
        } else if (score >= 70) {
            System.out.println("Sizin qiymətiniz: C");
        } else if (score >= 60) {
            System.out.println("Sizin qiymətiniz: D");
        } else {
            System.out.println("Sizin qiymətiniz: F");
        }

    }
}
