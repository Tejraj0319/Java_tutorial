public class MultilevelInheritance {
    public static void main(String[] args) {
		Student2 s = new Student2(1, "John");
		s.collegedetails();
		s.departmentdetails();
		s.studentdetails();
	}
}
//Generalized object
class College2
{
	String cname;
	String clocation;
	
	public College2(String name, String loc)
	{
		this.cname = name;
		this.clocation = loc;
	}
	public void collegedetails()
	{
		System.out.println("College_name:"+cname+" "+"College_location:"+clocation);
	}
}
//Specialized object & Generalized object
class Department extends College2
{
	int dcode;
	String dname;
	
	public Department(int code, String name)
	{
		super("AITM", "Belgaum"); // invokes the constructor of College2 class
		this.dcode = code;
		this.dname = name;
	}
	public void departmentdetails()
	{
		System.out.println("Department_code:"+dcode+" "+"Department_name:"+dname);
	}
}
//Specialized object
class Student2 extends Department
{
	int sid;
	String sname;
	
	public Student2(int id, String name)
	{
		super(123, "CSE"); // invokes the constructor of Department class
		this.sid = id;
		this.sname = name;
	}
	public void studentdetails()
	{
		System.out.println("Student_Id:"+sid+" "+"Student_name:"+sname);
	}
}