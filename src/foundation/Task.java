package foundation;

import java.util.Scanner;

    public class Task {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int c = scanner.nextInt();

            if (a % 2 != 0 && b % 2 != 0 && c % 2 != 0) {
                System.out.println("Hamısı təkdir: YES");
            } else if (a % 2 == 0 && b % 2 == 0 && c % 2 == 0)
                System.out.println("Hamısı cütdür: YES");
            else
                System.out.println("NO");
        }
}
