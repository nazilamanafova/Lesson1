import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class LoopExercises {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("""
                    1. n-den 1-e qeder ters cap et
                    2. Ededin reqemlerinin cemi
                    3. Duzgun soz daxil edilene qeder
                    4. 0 daxil edilene qeder ededlerin cemi
                    5. Random eded tapma oyunu
                    6. Cem 30-u kecene qeder daxil etme
                    7. Reqemlerin ceminin hasile nisbeti
                    8. Ededin 2-ci reqemini tapmaq
                    9. 0-dan 500-e qeder mukemmel ededler
                    10. Proqrami dayandir
                    """);
            System.out.println("Seciminiz: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: //n-den 1-e qeder
                    System.out.println("n");
                    int n = sc.nextInt();
                    while (n >= 1) {
                        System.out.println(n + " ");
                        n--;
                    }
                    System.out.println();
                    break;
                case 2: // reqemlerin cemi
                    System.out.println("number: ");
                    int number = sc.nextInt();
                    int sum = 0;
                    while (number > 0) {
                        sum += number % 10;
                        number /= 10;
                    }
                    System.out.println("Reqemlerin cemi: ");
                    break;
                case 3: //duzgun soz daxil edilene qeder
                    String word = "java";
                    String search = null;
                    int count = 0;
                    do{
                        count++;
                        search = sc.next();
                    }while (!search.equals(word));

                    System.out.println("OK");
                    break;
                case 4: // 0 daxil edilene qeder cem
                    sum = 0;
                    int num;
                    do {
                        System.out.println("Eded daxil edin (0 daxil edildikde dayanir): ");
                        num = sc.nextInt();
                        sum += num;
                    } while (num != 0);
                    System.out.println("Cem: " + sum);
                    break;
                case 5:
                    Random r = new Random();
                    int secret = r.nextInt(10)+ 1;
                    int guess;
                    count = 0;
                    do {
                        System.out.println("Texmin edin (1-10): ");
                        guess = sc.nextInt();
                        count++;
                    }while (guess != secret);
                    System.out.println("Tapdiniz. Cehd sayi: " + count);
                    break;
                case 6: //cem 30-u kecene qeder
                    sum = 0;
                    do {
                        System.out.println("Eded daxil edin: ");
                        num = sc.nextInt();
                        sum += num;
                    } while (sum < 30);
                    if (sum == 30)
                        System.out.println("OK");
                    else
                        System.out.println("Cem: " + sum);
                    break;
                case 9:
                    System.out.println("0-dan 500-e qeder mukemmel ededler: ");
                    for (int i = 1; i <= 500 ; i++) {
                        sum = 0;
                        for (int j = 1; j < i; j++) {
                            if (i % j == 0) sum +=j;
                        }
                        if (sum == i)
                            System.out.println(i + " ");
                    }
                    System.out.println();
                    break;
                case 10:
                    System.out.println("Proqram dayandirildi.");
                    break;


                    }



        }while (choice != 10);
    }
}
