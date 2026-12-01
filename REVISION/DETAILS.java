package REVISION;

public class DETAILS {
	public static void printDetails(studdetails s) {
		System.out.println(s.name);
		System.out.println(s.rollno);
		System.out.println(s.fees);
		
		
	}
	
	public static void main(String[] args) {
		studdetails s1=new studdetails();
		s1.name="SRK";
		s1.rollno=21;
		s1.fees=5500.00;
		
		studdetails s2=new studdetails();
		s2.name="SRK";
		s2.rollno=22;
		s2.fees=5600.00;
		
		studdetails s3=new studdetails();
		s3.name="SRK";
		s3.rollno=23;
		s3.fees=5700.00;
	printDetails(s1);
	
}

	
}
