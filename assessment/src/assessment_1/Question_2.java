/*"Secure Assets Private Ltd", a small company that deals with lockers has recently
started manufacturing digital locks which can be locked and unlocked using PINs
(passwords). You have been asked to work on the module that is expected to generate
PINs using three input numbers. Assumptions: The three given input numbers will
always consist of three digits each i.e. each of them will be in the range >=100 and
<=999 (8 Marks)
100 <= input1 <= 999
100 <= input2 <= 999
100 <= input3 <= 999
Below are the rules for generating the PIN -
- The PIN should be made up of 4 digits
- The unit (ones) position of the PIN should be the least of the units position of the
three input numbers
- The tens position of the PIN should be the least of the tens position of the three
input numbers
- The hundreds position of the PIN should be the least of the hundreds position of the
three input numbers*/
package assessment_1;
import java.util.*;
public class Question_2 {

	public static void main(String[] args) {
		Scanner m=new Scanner(System.in);
		System.out.println("Input 1:");
		int x1=m.nextInt();
		System.out.println("Input 2:");
		int x2=m.nextInt();
		System.out.println("Input 3:");
		int x3=m.nextInt();
		 
		//For Input1
		int ones1=x1%10;
		x1/=10;
		int tens1=x1%10;
		x1/=10;
		int huns1=x1%10;
		
		// Input2 digits
		int ones2=x2%10;
		x2/=10;
		int tens2=x2%10;
		x2/=10;
		int huns2=x2%10;
		
		// Input3 digits
		int ones3=x3%10;
		x3/=10;
		int tens3=x3%10;
		x3/=10;
		int huns3=x3%10;
		
		// Least digits
		int ones=Math.min(ones1,Math.min(ones2, ones3));
		int tens=Math.min(tens1, Math.min(tens2, tens3));
		int hundreds=Math.min(huns1,Math.min(huns2, huns3));
		
		// Find largest digit among all digits
		int thousands = Math.max(Math.max(Math.max(ones1, tens1), huns1),Math.max(Math.max(ones2, tens2), Math.max(huns2, Math.max(ones3, Math.max(tens3, huns3)))));
		int pin = thousands * 1000 + hundreds * 100 + tens * 10 + ones;
		System.out.println("PIN: "+pin);
		m.close();
		
	}

}
