package again2LambdaAndStreamAPI.MetaVerse;

import static again2LambdaAndStreamAPI.MetaVerse.NotificationType.EMAIL;

public class Main {
    public static void main(String[] args) {
        NotificationManager manager = new NotificationManager();

        manager.registerHandler(EMAIL,
                n -> System.out.println("EMAIL: " + n.getMessage())
        );
        manager.registerHandler(NotificationType.SMS,
                n -> System.out.println("SMS отправлено: " + n.getMessage())
        );
        manager.registerHandler(NotificationType.PUSH,
                n -> System.out.println("PUSH уведомление: " + n.getMessage())
        );

        Notification n1 = new Notification(NotificationType.EMAIL, "Hello!");
        Notification n2 = new Notification(NotificationType.SMS, "Code 1234");

        manager.sendNotification(n1);
        manager.sendNotification(n2);
    }
}