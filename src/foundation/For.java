package foundation;

public class For {
    public static void main(String[] args) {

        for (int i = 1; i <= 10; i = i + 1) {
            System.out.println(i);

        }
        System.out.println();

        // yalniz cut
        for (int i = 0; i <= 10; i = i + 2) {
            System.out.println(i);
        }
        System.out.println();

        //10dan 1e qeder geri
        for (int i = 10; i >= 0; i--) {
            System.out.println(i);
        }
        System.out.println();
        //1den 50e qeder 7e bolunenler
        for (int i = 1; i <= 50 ; i = i++) {
            if (i % 7 == 0) {
                System.out.println(i);
            }
        }
            System.out.println();
            int sum = 0;
            for (int i = 1; i <= 100; i = i++) {
                sum += i;
                System.out.println(i);
            }

        }
    }



