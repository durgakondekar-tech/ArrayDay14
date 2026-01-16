//Given an array of integers, check whether all elements are unique.
//If any element repeats, print NO, otherwise print YES.

package ArrayTask;
import java.util.Scanner;
public class Task2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read size of array
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		//read array elements
		for(int i=0; i<n; i++) {
			arr[i]=sc.nextInt();
		}
		
		boolean isUnique = true;
		
		//check for duplicates
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				if(arr[i]==arr[j]) {
					isUnique=false;
					break;
				}
			}
			if(!isUnique) {
				break;
			}
		}
		
		//output 
		if(isUnique) {
			System.out.println("YES");
		}
		else {
			System.out.println("NO");
		}
		sc.close();
	}
}
