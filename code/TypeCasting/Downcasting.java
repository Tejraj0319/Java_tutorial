class Animal {
    void eat() {
        System.out.println("eating...");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("barking...");
    }
}

public class Downcasting {
    public static void main(String args[]) {
        Animal a = new Dog();
        Dog d = (Dog) a; // downcasting
        d.bark();
    }
}