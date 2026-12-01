package constructors;

public class student {
	String name;
	int id;
	char gender;
	double fee;
	String branch;

	public student(String name, int id, char g, double f) {
		this.name=name;
		this.id=id;
		gender=g;
		fee=f;
	}
	public void profile() {
		System.out.println(name);
		System.out.println(id);
		System.out.println(gender);
		System.out.println(fee);
		System.out.println(branch);
		
		
	}

}
