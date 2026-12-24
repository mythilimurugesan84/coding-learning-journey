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
	for(int i=0;i<arr.length;i++){
	   System.out.print(arr[i]+" ");
	}
	int sum=0;
	for(int i=0;i<arr.length;i++){
	    if(i%2==0){
	        sum=arr[i]+sum;
	    }
	}
	System.out.println("Sum of numbers at even indices is "+sum);
	}
}
