import java.util.Scanner;

public class Cedvel {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("number: ");

        int number = sc.nextInt();

        for (int i = 1; i <= 10 ; i++) {
            System.out.println(number + " * " + i + " = " + (number * i));
        }
    }
}
