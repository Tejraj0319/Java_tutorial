// package Object Relationships.Aggregation (Weak HAS-A);


class Student {
    int sid;
    String sname;

    public Student(int sid, String sname) {
        this.sid = sid;
        this.sname = sname;
    }

    public void studentDetails() {
        System.out.println("Student ID: " + sid + " " + "Student Name: " + sname);
    }
}

class College {
    String cname;
    String cLoc;
    // dependant class object reference
    Student st;
    
    // optional constructor for aggregation
    public College(String cname, String cLoc) {
        this.cname = cname;
        this.cLoc = cLoc;
    }

    public void collegeDetails() {
        System.out.println("College Name: " + cname + " " + "College Location: " + cLoc);
    }

    // helper method
    public  void studentHelper(){
        st = new Student(1, "RAJESH");
    }
}

public class collegeStudent {
    public static void main(String[] args) {
        College c = new College("zcoer", "Satara");
        c.collegeDetails();
        c.studentHelper();
        c.st.studentDetails();
    }
}