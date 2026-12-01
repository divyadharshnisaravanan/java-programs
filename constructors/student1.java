package constructors;

public class student1 {
	String name;
	int id;
	int marks;

	public student1() {
		// TODO Auto-generated constructor stub
	}
	public student1(String name, int marks) {
		this.name=name;
		this.marks=marks;
	}
	public student1(String name, int marks, int id) {
		this.name=name;
		this.marks=marks;
		this.id=id;
	}
	public void profile() {
		System.out.println(name);
		System.out.println(id);
		System.out.println(marks);
	}
}
	
	
