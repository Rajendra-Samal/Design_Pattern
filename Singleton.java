package DesignPattern.com;
//SingletonClass = only one object can create and
//When that instance is used frequently (so object creation overhead should be avoided).
public class Singleton {
    private static Singleton instance = null;

    // Private constructor to prevent instantiation
    private Singleton() {
    }

    // Static method to provide the single instance
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    public void display() {
        System.out.println("Hello from the singleton instance");
    }

    public static void main(String[] args) {
        Singleton instance1 = Singleton.getInstance();
        Singleton instance2 = Singleton.getInstance();

        instance1.display();

        if (instance1 == instance2) {
            System.out.println("instance1 and instance2 are the same instance");
        } else {
            System.out.println("Different instances exist (not a proper singleton)");
        }
    }
}
