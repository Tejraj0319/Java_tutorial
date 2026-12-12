// package Object Relationships.Composition (Strong HAS-A);

class CollegeAndStudent{
    public static void main(String[] args){
        // dependant type object(stud) is instantiated along with depending type object(clg)
        College c = new College("MIT", "Cambridge", new Student(101, "John"));
        c.collegeDetails();
        c.st.studentDetails();
    }
}

class Student{
    int sid;
    String sname;
    // IN composition in "dependant class" constructor is optional
    Student(int sid, String sname){
        this.sid = sid;
        this.sname = sname;
    }
    public void studentDetails(){
        System.out.println("Student ID: "+sid + " "+ "Student Name: "+sname);
    }
}

class College{
    String cname;
    String cLoc;
    // dependant class object reference
    Student st;
    // compulsory constructor for composition of dependant class object reference
    public College(String cname, String cLoc, Student st){
        this.cname = cname;
        this.cLoc = cLoc;
        this.st = st;
    }
    public void collegeDetails(){
        System.out.println("College Name: "+cname + " "+ "College Location: "+cLoc);
    }
}