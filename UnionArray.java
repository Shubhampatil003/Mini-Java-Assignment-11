import java.util.Scanner;

public class UnionArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("No. of elements in 1st array : ");
		int n=sc.nextInt();
		System.out.println("Enter Elements : ");
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("No. of elements in 2nd array : ");
		int m=sc.nextInt();
		System.out.println("Enter Elements : ");
		int brr[]=new int[m];
		
		for(int i=0;i<brr.length;i++) {
			brr[i]=sc.nextInt();
		}
		
		int crr[]=new int[n+m];
		
		for(int i=0;i<arr.length;i++) {
			crr[i]=arr[i];
		}
		
		for(int i=0;i<brr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(brr[i]==arr[j])
				brr[i]=0;
			}
			
		}
		
		for(int i=0;i<brr.length;i++) {
			if(brr[i]!=0)
				crr[n]=brr[i];
			n++;
		}
		
		System.out.println("Union of two Arrays is : ");
		
		for(int i=0;i<crr.length;i++) {
			if(crr[i]!=0)
			System.out.println(crr[i]);
		}
		

	}

}
