package creational;

/**
 * Factory Design Pattern decides at runtime which class to instantiate
 * and returns the object through a common interface
 * without exposing the creation logic to the client.
 */
public class FactoryDesignPattern {

    /**
     * this main method act as client like frontend or anything
     * @param args
     */
    public static void main(String[] args) {
        // Client does NOT use 'new'
        Send notification1 = NotificationFactory.createNotification("sms");
        notification1.push();

        Send notification2 = NotificationFactory.createNotification("email");
        notification2.push();

        Send notification3 = NotificationFactory.createNotification("push");
        notification3.push();
    }
}

/**
 * main interface which define method to push notification
 */
interface Send {
    void push();
}


/**
 * type of notification
 */
class SmsNotification implements Send {

    @Override
    public void push() {
        System.out.println("Sending SMS notification...");
    }
}

/**
 * type of notification
 */
class EmailNotification implements Send {

    @Override
    public void push() {
        System.out.println("Sending Email notification...");
    }
}

/**
 * type of notification
 */
class PushNotification implements Send {

    @Override
    public void push() {
        System.out.println("Sending Push notification...");
    }
}

/**
 * this act as a service class or utility class to create type of object
 */
class NotificationFactory {

    public static Send createNotification(String type) {

        if (type == null) {
            throw new IllegalArgumentException("Type cannot be null");
        }

        return switch (type.toLowerCase()) {

            case "sms" -> new SmsNotification();

            case "email" -> new EmailNotification();

            case "push" -> new PushNotification();

            default -> throw new IllegalArgumentException("Invalid notification type: " + type);
        };
    }
}
