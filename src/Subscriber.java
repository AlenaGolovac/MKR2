// Файл: Subscriber.java
/**
 * Інтерфейс Спостерігача (Subscriber) - визначає метод update()
 * для отримання сповіщень від Розсильника (EventManager).
 */
public interface Subscriber {
    /**
     * Метод, що викликається EventManager для сповіщення модуля про подію.
     * @param eventType Тип події (наприклад, "LOGIN_SUCCESS", "ACCESS_ERROR").
     * @param message Повідомлення, що стосується події.
     */
    void update(String eventType, String message);
}