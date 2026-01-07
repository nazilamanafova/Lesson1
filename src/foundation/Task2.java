package foundation;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("kg");
        float weightKg = sc.nextFloat();

        System.out.println("cm");
        int heightCm = sc.nextInt();

        float heightM = heightCm / 100f;

        float bmi = weightKg / (heightM * heightM);

        String category;

        if (bmi < 18.5 ) {
            category = "Zeif cekili";
        } else if (bmi < 25) {
            category = "Normal";
        } else if (bmi < 30) {
            category = "Artiq cekili";
        }else {
            category = "Obez";
        }

        System.out.println( "BMI: " + bmi + "  " + category );
    }


}
