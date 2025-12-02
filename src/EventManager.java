// Файл: EventManager.java
import java.util.ArrayList;
import java.util.List;

/**
 * Клас EventManager: Реалізує патерни Одинак (Singleton) та Розсильник (Publisher).
 * Існує в єдиному екземплярі та сповіщає всіх підписників.
 */
public class EventManager {
    // 1. Приватний статичний екземпляр для патерну Одинак
    private static EventManager instance;

    // Список підписників (Subscriber)
    private final List<Subscriber> subscribers;

    // Приватний конструктор, щоб гарантувати єдиний екземпляр
    private EventManager() {
        subscribers = new ArrayList<>();
        //System.out.println("-> EventManager створено (Одинак).");
    }

    // 2. Статичний метод для отримання єдиного екземпляра
    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    // Метод для підписки модуля
    public void subscribe(Subscriber s) {
        subscribers.add(s);
        System.out.println("✅ " + s.getClass().getSimpleName() + " підписався.");
    }

    // Метод для сповіщення всіх підписників про подію
    public void notifySubscribers(String eventType, String message) {
        System.out.println("\n*** EventManager: Розсилає подію [" + eventType + "] ***");
        for (Subscriber s : subscribers) {
            s.update(eventType, message);
        }
    }
}