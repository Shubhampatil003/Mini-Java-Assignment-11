import java.util.Scanner;

public class CheckArrayEqual {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("no. of elements in 1st Array : ");
		int n=sc.nextInt();
		System.out.println("Enter Elements : ");
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		System.out.println("no. of elements in 2nd Array : ");
		int m=sc.nextInt();
		System.out.println("Enter Elements : ");
		int brr[]=new int[m];
		
		for(int i=0;i<brr.length;i++) {
			brr[i]=sc.nextInt();
		}
		
		if(arr.length==brr.length) {
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<brr.length;j++) {
					if(arr[i]==brr[j])
						arr[i]=0;
				}
			}
		}
		
		boolean flag=true;
		for(int i=0;i<arr.length;i++) {
			flag=true;
			if(arr[i]!=0) {
				flag=false;
				break;
			}
			
				
		}
		if(flag)
			System.out.println("Arrays are Equal !!");
		else
			System.out.println("Arrrays are not Equal !!");
		
		
		

	}

}
