import java.util.Scanner;

public class Second {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = "java";
        String search = null;
        int count = 0;
        do {
            count++;
            search = scanner.next();
        } while (!search.equals(text));

            System.out.println(count);

         while (!text.equals(search)) {
             System.out.println(count);
         }
         do {
             System.out.println("do while");
         }while (!text.equals(count));
    }

}
