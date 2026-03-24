package week3workshop3;
	import java.util.Scanner;

	public class q2 {
	    public static void main(String[] args) {
	        Scanner s = new Scanner(System.in);

	        System.out.print("Enter number of elements: ");
	        int n = s.nextInt();

	        float arr[] = new float[n];
	        float sum=0;

	        System.out.println("Enter numbers:");
	        for(int i=0;i<n;i++){
	            arr[i]=s.nextFloat();
	            sum=sum+arr[i];
	        }

	        float avg=sum/n;

	        System.out.println("Sum = "+sum);
	        System.out.println("Average = "+avg);

	        s.close();
	    }
	}

