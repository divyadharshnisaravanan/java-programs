package REVISION;

public class armstrong {
	public static int power(int base, int expo) {
		int res=1;
		for(int i=1;i<=expo;i++) {
			res=res*base;
		}
			return res;	
	}
	public static int digitCount(int num) {
		int count=0;
		while(num!=0) {
			count++;
			num=num/10;
	}
		return count;

}
	public static boolean isArmstrong(int num) {
		int digCount=digitCount(num);
		int sum=0;
		int temp=num;
		while(num!=0) {
			int last=num%10;
			sum=sum+power(last,digCount);
			num=num/10;
		}
		return sum == temp;
	}
	public static void main(String[] args) {
		System.out.println(isArmstrong(153));
		
	}
}