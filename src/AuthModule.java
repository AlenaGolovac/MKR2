// Файл: AuthModule.java
/**
 * Модуль Авторизації: Генерує події (наприклад, при авторизації користувача).
 * Також може бути підписником, хоча в цьому прикладі він лише генерує.
 */
public class AuthModule {
    private final EventManager eventManager;

    public AuthModule(EventManager manager) {
        this.eventManager = manager;
    }

    /**
     * Імітація успішної авторизації.
     * При успіху генерує подію "Користувач увійшов".
     */
    public void authorizeUser(String username, String password) {
        System.out.println("\n[AuthModule] Спроба авторизації користувача: " + username);
        // Імітація успіху
        if (username.equals("admin") && password.equals("pass")) {
            String event = "Користувач увійшов";
            String msg = "Користувач " + username + " успішно авторизувався.";

            // Виводить на екран повідомлення відповідно до вимог
            System.out.println("[AuthModule] генерує подію: AuthModule. Користувач авторизувався.");

            // Розсилаємо подію через Менеджер
            eventManager.notifySubscribers("LOGIN_SUCCESS", msg);
        } else {
            // Імітація помилки
            String event = "Помилка доступу";
            String msg = "Невдала спроба авторизації для " + username + ".";

            // Виводить на екран повідомлення відповідно до вимог
            System.out.println("[AuthModule] генерує подію: AuthModule. Користувач авторизувався.");

            // Розсилаємо подію через Менеджер
            eventManager.notifySubscribers("ACCESS_ERROR", msg);
        }
    }
}
