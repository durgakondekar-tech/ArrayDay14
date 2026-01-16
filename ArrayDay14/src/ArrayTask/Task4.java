//an array is said to be palindrome if it reads the same from left to right and right to left
//Write a Java program to check whether the given array is a palindrome.
//Input Format
//● First line: Integer n
//● Second line: n space-separated integers


package ArrayTask;
import java.util.Scanner;
public class Task4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		//input array elements
		System.out.println("ENTER NUMBER OF ELEMENTS");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		//input array elements
		System.out.println("ENTER ARRAY ELEMENTS");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		boolean isPalindrome=true;
		
		//check palindrome
		for(int i=0;i<n;i++) {
			if(arr[i]!=arr[n-1-i]) {
				isPalindrome = false;
				break;
			}
		}
		
		//output
		if(isPalindrome) {
			System.out.println("ARRAY IS A PALINDROME");
		}
		else {
			System.out.println("ARRAY IS NOT A PALINDROME");
		}
		sc.close();
	}
}
