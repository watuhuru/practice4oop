package practice4.part2.task5;

/** Задание 5, шаг 1: создание исключения при ключе null. */
public class ThrowsDemo {
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        System.out.println("Данные для ключа: " + key);
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        demo.getDetails("example");
        // Намеренно оставлено необработанным для демонстрации сообщения и стека.
        demo.getDetails(null);
    }
}
