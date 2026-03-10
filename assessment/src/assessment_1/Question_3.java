/*3. A mathematician wants to check whether a given positive number is a "Perfect
Number" or not. They input a positive integer, and the program determines if the
number equals the sum of its proper divisors (factors excluding the number itself).
The mathematician receives a message indicating whether the number is perfect or
not. (6 Marks)
Sample Input: Enter a positive integer: 6
Sample Output: The given number is perfect
Sample Input: Enter a positive integer: 65
Sample Output: The given number is not perfect*/
package assessment_1;
import java.util.*;
public class Question_3 {

	public static void main(String[] args) {
		Scanner m=new Scanner(System.in);
		System.out.println("Enter positive integer:");
		int num=m.nextInt();
		int sum=0;
		if(num<0) {
			System.out.println("Enter positive number");
			return;
		}
		for(int i=1;i<=num/2;i++) {
			if(num%i==0) {
				sum=sum+i;
			}
		}
		//System.out.println(sum);
		System.out.println(sum==num?"The given number is perfect":"The given number is not perfect");
		

	}

}
