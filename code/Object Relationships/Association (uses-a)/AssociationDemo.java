// package Object Relationships.Association (uses-a);

class Teacher {
    private String name;
    Teacher(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void teach(Student student) {
        System.out.println(
            name + " teaches " + student.getName()
        );
    }
}
class Student {
    private String name;
    private Teacher teacher;
    Student(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void assignTeacher(Teacher teacher) {
        this.teacher = teacher;
    }
    public void learn() {
        if (teacher == null) {
            System.out.println(name + " has no teacher assigned.");
        } else {
            System.out.println(
                name + " learns from " + teacher.getName()
            );
        }
    }
}
public class AssociationDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Rajesh");
        Teacher t1 = new Teacher("Anita");
        s1.learn();
        s1.assignTeacher(t1);
        t1.teach(s1);
        s1.learn();
    }
}
