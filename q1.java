package week3workshop3;
	import java.util.Scanner;

	public class q1 {
	    public static void main(String[] args) {

	        Scanner s = new Scanner(System.in);

	        System.out.print("Enter size of array: ");
	        int n = s.nextInt();

	        int arr[] = new int[n];

	        System.out.println("Enter elements:");
	        for(int i=0;i<n;i++){
	            arr[i]=s.nextInt();
	        }

	        System.out.println("Array in reverse:");
	        for(int i=n-1;i>=0;i--){
	            System.out.print(arr[i]+" ");
	        }

	        s.close();
	    }
	}
