// Файл: UserInterface.java
/**
 * Модуль Інтерфейсу Користувача: Отримує події та відображає відповідні повідомлення.
 */
public class UserInterface implements Subscriber {
    @Override
    public void update(String eventType, String message) {
        String displayMessage;

        // Обробка різних типів подій
        switch (eventType) {
            case "LOGIN_SUCCESS":
                // Наприклад, при авторизації користувача ("UserInterface. Ласкаво просимо!")
                displayMessage = "Ласкаво просимо! (" + message + ")";
                break;
            case "LOGOUT":
                displayMessage = "До побачення. Сесію завершено.";
                break;
            case "ACCESS_ERROR":
                displayMessage = "Помилка! Спробуйте ще раз.";
                break;
            default:
                displayMessage = "Системне сповіщення: " + message;
                break;
        }

        System.out.println("    🖥️ [UserInterface] Відображає: " + displayMessage);
    }
}