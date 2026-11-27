package practice4.part2.task6;

/** Задание 6, шаг 3: обработка исключения в вызывающем методе. */
public class ThrowsDemoHandled {
    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Не удалось получить данные: " + e.getMessage());
        }
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemoHandled demo = new ThrowsDemoHandled();
        demo.printMessage("example");
        demo.printMessage(null);
        System.out.println("Программа продолжает работу.");
    }
}
