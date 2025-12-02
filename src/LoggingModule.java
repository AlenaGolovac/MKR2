// Файл: LoggingModule.java
/**
 * Модуль Логування: Отримує події і записує їх у лог (виводимо в консоль).
 */
public class LoggingModule implements Subscriber {
    @Override
    public void update(String eventType, String message) {
        // Логування отримує події і записує їх у лог
        String logEntry = String.format("[LoggingModule] LOG: Тип='%s', Повідомлення='%s'", eventType, message);
        System.out.println("    📝 " + logEntry);
    }
}
