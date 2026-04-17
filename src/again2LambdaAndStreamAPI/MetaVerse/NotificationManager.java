package again2LambdaAndStreamAPI.MetaVerse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class NotificationManager {
    Map<NotificationType, List<Consumer<Notification>>> manager = new HashMap<>();

    public void registerHandler(NotificationType type, Consumer<Notification> handler) {
        if (!manager.containsKey(type)) {
            manager.put(type, new ArrayList<>());
        }
        manager.get(type).add(handler);
        System.out.println("Обработчик добавлен");
    }

    public void sendNotification(Notification notification) {
        NotificationType type = notification.getType();
        List<Consumer<Notification>> handlers = manager.get(type);

        if (handlers == null) {
            System.out.println("Обработчика нет");
            return;
        } else {
            for (Consumer<Notification> handler : handlers) {
                handler.accept(notification);
            }
        }
    }
}
