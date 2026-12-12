class Animal{
    void eat(){
        System.out.println("eating...");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("barking...");
    }
}

public class Upcasting {
    public static void main(String args[]){
        Animal a = new Dog(); //upcasting
        a.eat();
        //a.bark(); //compile time error
    }
}
