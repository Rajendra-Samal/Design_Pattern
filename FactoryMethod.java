package DesignPattern.com;
//“Define an interface for creating an object, but let subclasses decide which class to instantiate.
// Product interface - defines the notification behavior
interface Notification {
    void notifyUser();
}

// Concrete Products
class SMSNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("SMS: Your order #123 has shipped!");
    }
}

class EmailNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Email: Dear customer, your order #123 has shipped.");
    }
}

class PushNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Push: Order #123 shipped! 📦");
    }
}

// Creator (Abstract Factory) - defines factory method
abstract class NotificationCreator {
    // Factory method - subclasses decide what to create
    public abstract Notification createNotification();

    // Business method that uses the factory method
    public void sendNotification() {
        Notification notification = createNotification();
        notification.notifyUser();
    }
}

// Concrete Creators - each overrides factory method
class SMSNotificationCreator extends NotificationCreator {
    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}

class EmailNotificationCreator extends NotificationCreator {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

class PushNotificationCreator extends NotificationCreator {
    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
}

// Client code - clean, no switch/if-else
public class FactoryMethod {
    public static void main(String[] args) {
        // Polymorphic usage - client works with abstract creator
        NotificationCreator smsCreator = new SMSNotificationCreator();
        NotificationCreator emailCreator = new EmailNotificationCreator();
        NotificationCreator pushCreator = new PushNotificationCreator();

        System.out.println("=== Notification System ===");
        smsCreator.sendNotification();
        // Output: SMS: Your order #123 has shipped!

        emailCreator.sendNotification();
        // Output: Email: Dear customer, your order #123 has shipped.

        pushCreator.sendNotification();
        // Output: Push: Order #123 shipped! 📦

        System.out.println("\n=== Adding new WhatsApp notification ===");
        // Easy to extend - just add new creator (Open-Closed Principle)
    }
}
