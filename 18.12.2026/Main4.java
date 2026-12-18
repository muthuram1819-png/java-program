package polymorphism;

class Notification {
    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotification extends Notification {
    
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}

class SMSNotification extends Notification {
    
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {
    
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Main4 {

    static void send(Notification n) {
        n.sendNotification("Hello Employees");
    }

    public static void main(String[] args) {

        Notification n1 = new EmailNotification();
        Notification n2 = new SMSNotification();
        Notification n3 = new PushNotification();

        send(n1);
        send(n2);
        send(n3);
    }
}