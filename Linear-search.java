import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int size=sc.nextInt();
	int target=3;
	int [] arr=new int[size];
	for(int i=0;i<arr.length;i++){
	    arr[i]=sc.nextInt();
	}
		for(int i=0;i<arr.length;i++){
	    System.out.print(arr[i]+" ");
	}
	boolean found=false;
	for(int i=0;i<arr.length;i++){
	    if(arr[i]==target){
	      found=true;
	    }
	}
	if(found==true){
	     System.out.print("Element found ");
	}
	else{
	        System.out.print("Element not found ");
	    }
	}
}
