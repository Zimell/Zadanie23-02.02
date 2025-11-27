import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Practicum4 {
    public static void main(String[] args) {
        String input = "14 часов 09 минут. Месяц: 02, День: 14, Год: 1966.";

        printCorrectDateTime(input);
    }

    private static void printCorrectDateTime(String input) {
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("H часов m минут. Месяц: MM, День: dd, Год: yyyy.");
        LocalDateTime dateTime = LocalDateTime.parse(input, inputFormatter);

        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd_MM_yyyy|HH:mm");
        System.out.println(dateTime.format(outputFormatter));
    }
}