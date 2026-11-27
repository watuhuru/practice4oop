package practice4.part2.task7;

import java.util.Scanner;

/** Задание 7: пробрасывание проверяемого исключения по цепочке. */
public class ThrowsDemo {
    public void getKey(Scanner scanner) throws Exception {
        System.out.print("Введите ключ: ");
        if (!scanner.hasNextLine()) {
            System.out.println("Ввод завершён.");
            return;
        }
        String key = scanner.nextLine();
        printDetails(key);
    }

    public void printDetails(String key) throws Exception {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            // Метод не может обработать ошибку и передаёт её вызывающему коду.
            throw e;
        }
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            try {
                new ThrowsDemo().getKey(scanner);
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
                e.printStackTrace(System.out);
            }
        }
    }
}
