package REVISION;

public class array {
	public static void print(int[] arr){
		int sum=0;
		int count=0;
		for(int i=0;i<=arr.length-1;i++) {
			sum+=arr[i];
			count++;
		}
		System.out.println(sum);
		System.out.println(sum/count);
	}
	public static void main(String[] args) {
		int[] arr= {10,20,30,40,50};
		print(arr);
	}
	}
	