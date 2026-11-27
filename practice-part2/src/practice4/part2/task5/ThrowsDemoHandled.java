package practice4.part2.task5;

/** Задание 5, шаг 2: обработка исключения внутри метода. */
public class ThrowsDemoHandled {
    public void getDetails(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
            System.out.println("Данные для ключа: " + key);
        } catch (NullPointerException e) {
            System.out.println("Ошибка в getDetails: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ThrowsDemoHandled demo = new ThrowsDemoHandled();
        demo.getDetails("example");
        demo.getDetails(null);
        System.out.println("Программа продолжает работу.");
    }
}
