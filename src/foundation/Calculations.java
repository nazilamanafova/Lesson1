package foundation;

import java.util.Scanner;

public class Calculations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean shert = true;
        while (shert) {
            System.out.println("""
                    menyu
                    1.Valyuta ceviricisi
                    2.BMI
                    3.Vergi hesablayici
                    4.Grade kalkulyatoru
                    5.Taksi haqqi hesablayici
                    6.Ucbucaq novu teyini
                    """);

            int menyu = sc.nextInt();
            switch (menyu) {
                case 1:
                    System.out.println("Valyuta ceviricisi");
                    double amount = sc.nextDouble();

                    System.out.println("From(AZN/USD/EUR): ");
                    String from = sc.next();

                    System.out.println("To(AZN/USD/EUR): ");
                    String to = sc.next();

                    double result = 0;
                    boolean valid = true;
                    if (from.equals(to)) {
                        result = amount;
                    } else if (from.equals("AZN")) {
                        if (to.equals("USD")) result = amount * 0.59;
                        else if (to.equals("EUR")) result = amount * 0.54;
                        else valid = false;
                    } else if (from.equals("USD")) {
                        if (to.equals("AZN")) result = amount * 1.70;
                        else valid = false;
                    } else if (from.equals("EUR")) {
                        if (to.equals("AZN")) result = amount * 1.85;
                        else valid = false;
                    } else {
                        valid = false;
                    }

                    if (valid) {
                        System.out.println("Nəticə: " + result + " " + to);
                    } else {
                        System.out.println("Sehv valyuta kodu daxil edildi");
                    }
                    break;

                case 2:
                    System.out.println("BMI");
                    System.out.println("kg");
                    float weightKg = sc.nextFloat();

                    System.out.println("cm");
                    int heightCm = sc.nextInt();

                    float heightM = heightCm / 100f;

                    float bmi = weightKg / (heightM * heightM);

                    String category;

                    if (bmi < 18.5) {
                        category = "Zeif cekili";
                    } else if (bmi < 25) {
                        category = "Normal";
                    } else if (bmi < 30) {
                        category = "Artiq cekili";
                    } else {
                        category = "Obez";
                    }

                    System.out.println("BMI: " + bmi + "  " + category);
                    break;

                case 3:
                    System.out.println("Vergi hesablayici");
                    double salary = sc.nextDouble();

                    System.out.println("Residentdir? (true/false):");
                    boolean isResident = sc.nextBoolean();

                    double tax = 0;
                    double netSalary = 0;

                    if (isResident) {
                        tax = 0;
                    } else if (salary <= 500) {
                        tax = 0;
                    } else if (salary <= 2000) {
                        tax = (salary - 500) * 0.10;
                    } else {
                        tax = (1500 * 0.10) + (salary - 2000) * 0.15;
                    }
                    netSalary = salary - tax;
                    System.out.println("Tutulacaq vergi: " + tax + " AZN");
                    System.out.println("Net maaş: " + netSalary + " AZN");
                    break;

                case 4:
                    System.out.println("Grade kalkulyatoru");
                    System.out.print("Qiymət (0-100): ");
                    int score = sc.nextInt();

                    if (score < 0 || score > 100) {
                        System.out.println("Xəta: 0–100 aralığında olmalıdır!");
                    } else if (score >= 90) {
                        System.out.println("Sizin qiymətiniz: A");
                    } else if (score >= 80) {
                        System.out.println("Sizin qiymətiniz: B");
                    } else if (score >= 70) {
                        System.out.println("Sizin qiymətiniz: C");
                    } else if (score >= 60) {
                        System.out.println("Sizin qiymətiniz: D");
                    } else {
                        System.out.println("Sizin qiymətiniz: F");
                    }
                    break;

                case 5:
                    System.out.println("Taksi haqqi hesablayici");
                    System.out.println("Mesafe (km): ");
                    double distanceKm = sc.nextDouble();

                    System.out.println("Gecedir?");
                    boolean night = sc.nextBoolean();

                    System.out.println("Age");
                    byte age = sc.nextByte();

                    // tarifler

                    double openingFare = 1.0;
                    double perKm = 0.7;
                    double nightExtra = 0.1;

                    double total = openingFare + distanceKm * perKm;

                    if (age < 12) {
                        total *= 0.5;
                    } else if (age >= 65) {
                        total *= 0.7;
                    }
                    System.out.println("Yekun mebleg; " + total + "AZN");
                    break;

                case 6:
                    System.out.println("Ucbucaq novu teyini");
                    System.out.print("Birinci tərəf");
                    int a = sc.nextInt();

                    System.out.print("İkinci tərəf");
                    int b = sc.nextInt();

                    System.out.print("Üçüncü tərəf");
                    int c = sc.nextInt();

                    if (a <= 0 || b <= 0 || c <= 0) {
                        System.out.println("Tərəflər müsbət olmalıdır");
                    } else if (a + b > c && a + c > b && b + c > a) {

                        if (a == b && b == c) {
                            System.out.println("Bu üçbucaq bərabərtərəfli üçbucaqdır");
                        } else if (a == b || a == c || b == c) {
                            System.out.println("Bu üçbucaq bərabəryanlı üçbucaqdır");
                        } else {
                            System.out.println("Bu üçbucaq müxtəliftərəfli üçbucaqdır");
                        }
                    } else {
                        System.out.println("Xəta: Bu tərəflərlə üçbucaq düzəldilə bilməz");
                    }
                    break;
                default:
                    System.out.println("Sehv secim");
            }


        }

    }
}
