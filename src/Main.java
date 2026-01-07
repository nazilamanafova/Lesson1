import jdk.jfr.TransitionFrom;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int menyu = sc.nextInt();
        switch (menyu) {
            case 1:
                System.out.println("Valyutaceviricisi");
                double amount = sc.nextDouble();

                System.out.println("From(AZE/USD/EUR): ");
                String from = sc.next();

                System.out.println("To(AZN/USD/EUR): ");
                String to = sc.next();
                double result = 0;

                break;
            case 2:
                System.out.println("BMI");

                break;
            case 3:
                System.out.println("Vergihesablayici");

                break;
            case 4:
                System.out.println("Gradecalculator");

                break;
            case 5:
                System.out.println("Taksihaqqihesablayici");

                break;
            case 6 :
                System.out.println("Ucbucaqnovuteyini");

                break;
            default:
                System.out.println("Sehv secim");
        }
    }
}
