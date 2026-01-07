import java.util.Scanner;

public class Fibonacci {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Fibonacci sirasi: ");
        int number = sc.nextInt();

        // for ile
        int a = 0 , b = 1;

        for (int i = 1; i <= number; i++) {
            System.out.println(a + " ");

            int sum = a + b;
            a = b;
            b = sum;

        }
        // while ile

        int c = 0, d = 1;
        int i = 1;
        while( i <= number){
            System.out.println(c + " ");
            int sum = c + d;
            c = d;
            d = sum;

            i++;

        }


    }
}
