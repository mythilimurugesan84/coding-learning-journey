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
	int count=0;
	for(int i=0;i<arr.length;i++){
	    if(arr[i]%2==0){
	        count++;
	    }
	}
	System.out.println("Number of even numbers in the array is "+count);
	}
}
