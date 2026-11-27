package practice4.part2.task6;

/** Задание 6, шаги 1–2: распространение исключения из getDetails. */
public class ThrowsDemo {
    public void printMessage(String key) {
        String message = getDetails(key);
        System.out.println(message);
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        demo.printMessage("example");
        // Показывает исходный стек: getDetails -> printMessage -> main.
        demo.printMessage(null);
    }
}
