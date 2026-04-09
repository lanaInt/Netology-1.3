import org.example.CustomsService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите год в формате yyyy:");
        int year = scanner.nextInt();
        int qtyDays = CustomsService.daysPerYear(year);

        System.out.print("Количество дней " + qtyDays);
    }
}