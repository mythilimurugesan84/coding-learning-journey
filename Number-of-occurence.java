import java.util.*;
public class Main
{
	public static void main(String[] args) {
	Scanner sc =new Scanner(System.in);
	int size=sc.nextInt();
	int[] arr =new int[size];
	for(int i=0;i<arr.length;i++){
	    arr[i]=sc.nextInt();
	}
	System.out.print("Enter target");
	int target=sc.nextInt();
	int count =0;
	for(int i=0;i<arr.length;i++){
	    if(arr[i]==target){
	        count++;
	    }
	}
	 if(count>1){
	   System.out.print("Number of occurence is "+count);
	}   
	else if(count==1){
	    System.out.print("Number of occurence is once");
	}
	else{
	    System.out.print("Element not found");
	}
}
}
