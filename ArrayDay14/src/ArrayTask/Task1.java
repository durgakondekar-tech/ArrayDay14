//You are given an array of integers representing daily profit and loss values.
//Write a Java program to count:
//● Number of positive values
//● Number of negative values
//● Number of zero values


package ArrayTask;
import java.util.Scanner;
public class Task1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read size of array
		int n = sc.nextInt();
		
		int positive=0;
		int negative=0;
		int zero=0;
		
		//read array elements and count
		for(int i=0; i<n; i++) {
			int num = sc.nextInt();
			
			if(num>0) {
				positive++;
			}
			else if(num<0) {
				negative++;
			}
			else {
				zero++;
			}
		}
		
		//output
		System.out.println("Positive :" + positive);
		System.out.println("Negative :" +negative);
		System.out.println("Zero :" +zero);
		
		sc.close();	
	}
}
