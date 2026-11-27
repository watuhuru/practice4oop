package practice4.part2.task7;

import java.util.Scanner;

/** Задание 7: альтернативный вариант — обработка внутри printDetails. */
public class ThrowsDemoHandled {
    public void getKey(Scanner scanner) {
        System.out.print("Введите ключ: ");
        if (!scanner.hasNextLine()) {
            System.out.println("Ввод завершён.");
            return;
        }
        printDetails(scanner.nextLine());
    }

    public void printDetails(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (Exception e) {
            System.out.println("Ошибка в printDetails: " + e.getMessage());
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
            new ThrowsDemoHandled().getKey(scanner);
            System.out.println("Программа продолжает работу.");
        }
    }
}
