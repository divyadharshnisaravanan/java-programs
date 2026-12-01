package REVISION;

public class count {
	public static void main( String[] args) {
		int num=12345678;
		int count=0;
		while(num!=0) {
			count++;
			num=num/10;
			
		}
		System.out.print(count);
		
	}
}
