import java.util.Scanner;

public class CountOccurance {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("No. of elements:");
		int n=sc.nextInt();
		System.out.println("Enter Array Elements : ");
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("Enter Element to Find Occurance : " );
		int key=sc.nextInt();
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==key)
				count++;
		}
		
		System.out.println("Number of Occurances of element " + key + " is " + count );

	}

}
