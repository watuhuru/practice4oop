package practice4.part2.task8;

import java.util.Scanner;

/** Задание 8: обработка исключения в getKey и повторный ввод. */
public class ThrowsDemo {
    public void getKey(Scanner scanner) {
        while (true) {
            System.out.print("Введите ключ: ");
            if (!scanner.hasNextLine()) {
                System.out.println("Ввод завершён.");
                return;
            }

            String key = scanner.nextLine();
            try {
                printDetails(key);
                return;
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Попробуйте ещё раз.");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new ThrowsDemo().getKey(scanner);
        }
    }
}
