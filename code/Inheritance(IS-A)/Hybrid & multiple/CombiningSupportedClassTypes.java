package Inheritance.Hybrid;

class Person {
    private String name;
    Person(String name) {
        this.name = name;
        System.out.println("Person Constructor");
    }
    public String getName() {
        return name;
    }
    public void showRole() {
        System.out.println("Person");
    }
}

class Student extends Person {
    Student(String name) {
        super(name);
        System.out.println("Student Constructor");
    }
    @Override
    public void showRole() {
        System.out.println("Student");
    }
}

class Teacher extends Person {
    Teacher(String name) {
        super(name);
        System.out.println("Teacher Constructor");
    }
    @Override
    public void showRole() {
        System.out.println("Teacher");
    }
}

class ResearchStudent extends Student {
    ResearchStudent(String name) {
        super(name);
        System.out.println("ResearchStudent Constructor");
    }
    @Override
    public void showRole() {
        System.out.println("Research Student");
    }
}

public class CombiningSupportedClassTypes {
    public static void main(String[] args) {
        Person obj = new ResearchStudent("Rajesh");
        System.out.println(obj.getName());
        obj.showRole();
    }
}
