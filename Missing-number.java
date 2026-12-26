import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int size=sc.nextInt();
	int[] arr=new int[size];
	for(int i=0;i<arr.length;i++){
	    arr[i]=sc.nextInt();
	}
	int sum=0;
	int total = (size + 1) * (size + 2) / 2;
	for(int i=0;i<arr.length;i++){
	   sum=sum+arr[i];
	        
	    }
	    System.out.print("Missing number: " +(total-sum));
	}
	}
