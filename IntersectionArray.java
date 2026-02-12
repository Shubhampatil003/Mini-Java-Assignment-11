import java.util.Scanner;

public class IntersectionArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("No. of elements in 1st array : ");
		int n=sc.nextInt();
		System.out.println("Enter elements :");
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("No. of elements in 2nd array : ");
		int m=sc.nextInt();
		System.out.println("Enter elements :");
		int brr[]=new int[m];
		
		for(int i=0;i<brr.length;i++) {
			brr[i]=sc.nextInt();
		}
		int crr[]=new int[n+m];
		
		System.out.println("Intersection of two arrays : ");
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<brr.length;j++) {
				if(arr[i]==brr[j]) {
					crr[i]=arr[i];
					System.out.println(crr[i]);		
				}
			}
			
		}
		
	}

}
