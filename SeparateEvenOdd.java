import java.util.Scanner;

public class SeparateEvenOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("No. of elements : ");
		int n=sc.nextInt();
		System.out.println("Enter Elements :");
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		int even[]=new int[n];
		int odd[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				even[i]=arr[i];
			}
			else
				odd[i]=arr[i];
		}
		
		System.out.println("Even Elements in given Array are :");
		for(int i=0;i<even.length;i++) {
			if(even[i]!=0)
				System.out.println(even[i]);
		}
		
		System.out.println("Odd Elements in given Array are : ");
		for(int i=0;i<odd.length;i++) {
			if(odd[i]!=0)
				System.out.println(odd[i]);
		}
		
	}

}
