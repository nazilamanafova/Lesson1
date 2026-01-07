import java.sql.SQLOutput;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true) {
            System.out.println("Ne etmek isteyirsiniz? ");
            System.out.println("""
                    1. Topla
                    2. Cix
                    3. Vur
                    4. Bol
                    5. Proqrami dayandir
                    """);
            choice = sc.nextInt();

            System.out.println("Birinci eded: ");
            int a = sc.nextInt();

            System.out.println("Ikinci eded: ");
            int b = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(a + b);
                    break;
                case 2:
                    System.out.println(a - b);
                    break;
                case 3:
                    System.out.println(a * b);
                    break;
                case 4:
                    System.out.println(a / b);
                    break;
                case 5:
                    System.exit(0);
                    break;
            }

        }
    }
}
