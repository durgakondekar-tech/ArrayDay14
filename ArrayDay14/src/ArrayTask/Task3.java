//You are given an array of integers.
//Write a Java program to count how many elements are greater than the first element of the
//array.

package ArrayTask;
import java.util.Scanner;
public class Task3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read size of array
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		//read array elements
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		int firstElement = arr[0];
		int count = 0;
		
		//count elements greater than first element
		for(int i=1;i<n;i++) {
			if(arr[i]>firstElement) {
				count++;
			}
		}
		
		System.out.println(count);
		sc.close();
	}
	
}
