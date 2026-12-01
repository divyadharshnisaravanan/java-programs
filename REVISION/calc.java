package REVISION;
import java.util.Scanner;

public class calc {
	public static void add(int a,int b) {
		int sum=a+b;
		System.out.println(sum);
		return;
	}
	public static void sub(int a,int b) {
		int diff=a-b;
		System.out.println(diff);
		return;
	}
	public static void mul(int a,int b) {
		int mul=a*b;
		System.out.println(mul);
		return;
	}
	public static void div(int a,int b) {
		if(a>=b && b!=0) {
		int div=a/b;
		System.out.println(div);
		}
		else {
		 System.out.print("invalid");
	}
	

}

public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter your operation:+,-,*,/");
	char operator=sc.next().charAt(0);
	System.out.println("enter a");
	int a=sc.nextInt();
	System.out.println("enter b");
	int b=sc.nextInt();
	switch(operator) {
	case '+':
		add(a,b);
		break;
	case '-':
		sub(a,b);
		break;
	case '*':
		mul(a,b);
		break;
	case '/':
		div(a,b);
		break;
		default: System.out.println("invalid operator");
	}
	}
}
	
