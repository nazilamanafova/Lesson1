package foundation;

public class Ternary {
    public static void main(String[] args){

        int number = 9;
        String result = (number % 2 == 0) ? "Evem" : "Odd";
        System.out.println(result);

        int n = -5;
        String type =  (n > 0) ? "Positive" : (n < 0) ? "Negative" : "Zero";
        System.out.println(type);

        int a = 12;
        int b = 20;
        int min = (a < b) ? a : b;
        System.out.println(min);
    }
}