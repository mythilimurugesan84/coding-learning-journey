import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int max = a[0];
        for (int i = 0; i < n; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.println("Maximum element: " + max);
        int[] diff = new int[n];
        for (int i = 0; i < n; i++) {
            diff[i] = max - a[i];
            System.out.println("Difference: " + diff[i]);
        }
        int min = Integer.MAX_VALUE;
        int element = a[0];
        for (int i = 0; i < n; i++) {
            if (diff[i] != 0 && diff[i] < min) {
                min = diff[i];
                element = a[i];
            }
        }
        System.out.println("Second largest element: " + element);
    }
}
