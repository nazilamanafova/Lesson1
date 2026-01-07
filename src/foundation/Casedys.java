package foundation;

public class Casedys {
    public static void main(String[] args) {
        int dayNumber = 3;
        String dayName = switch (dayNumber) {
            case 1 -> {
            yield "Monday";
            }
            case 2 -> {
                yield "Tuesday";
            }
            case 3 -> {
                yield "Wednesday";
            }
            default -> {
                yield " Invalid day";
            }
        };
        System.out.println(dayName);
    }
}

