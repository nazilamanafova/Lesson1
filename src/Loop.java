import java.util.Scanner;

public class Loop {
    public static void main (String[] args){

        int number = 321;
        int sum = 0;

        while (number > 0) {
            sum += number % 10;
            number = number / 10;
        }

        System.out.println(sum);

    }
}
