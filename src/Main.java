// Файл: Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("--- 1. Ініціалізація та налаштування Менеджера Подій (Одинак) ---");

        // 1. Отримати єдиний екземпляр EventManager (Одинак)
        EventManager manager = EventManager.getInstance();
        // Спробуємо отримати його ще раз, щоб перевірити, що це той самий об'єкт:
        // EventManager manager2 = EventManager.getInstance();
        // (manager == manager2) має бути true

        // 2. Створити мінімум три компоненти-підписники
        LoggingModule logger = new LoggingModule();
        UserInterface ui = new UserInterface();

        // Модуль авторизації буде використовувати менеджер для генерації подій
        AuthModule authModule = new AuthModule(manager);

        // 3. Підписати модулі на сповіщення
        manager.subscribe(logger);
        manager.subscribe(ui);
        // AuthModule лише генерує, тому його не підписуємо

        System.out.println("\n==============================================");
        System.out.println("--- 2. Демонстрація роботи: Успішна авторизація ---");
        System.out.println("==============================================");
        // AuthModule генерує подію -> EventManager розсилає -> Підписники отримують
        authModule.authorizeUser("admin", "pass");

        System.out.println("\n==============================================");
        System.out.println("--- 3. Демонстрація роботи: Помилка доступу ---");
        System.out.println("==============================================");
        authModule.authorizeUser("user", "wrong_pass");

        System.out.println("\n==============================================");
        System.out.println("--- 4. Демонстрація роботи: Вихід користувача (подія, згенерована іншим модулем) ---");
        System.out.println("==============================================");
        // EventManager сповіщає всіх підписаних
        manager.notifySubscribers("LOGOUT", "Користувач 'admin' завершив сесію.");
    }
}