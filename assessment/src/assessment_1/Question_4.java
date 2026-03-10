/*4. Given a start number and end number, you need to display the numbers inclusive but
“ding” for every 5th number and “dong” for every 10th number. (6 Marks)
Inputs: Starting number and Ending number
Outputs: Display “ding” for every 5th number and “dong” for every 10th number
Sample Input: 11, 40
Sample Output: 11 12 13 14 ding 16 17 18 19 dong 21 22 23 24 ding 26 27 28 29 dong
31 32 33 34 ding 36 37 38 39 dong */
package assessment_1;
import java.util.*;
public class Question_4 {

	public static void main(String[] args) {
		Scanner m=new Scanner(System.in);
		System.out.println("Number starts from:");
		int x=m.nextInt();
		System.out.println("Number ends with:");
		int y=m.nextInt();

		for(int i=x;i<=y;i++) {
			if(i%10==0)
				System.out.print("dong ");
			else if(i%5==0)
				System.out.print("ding ");
			else
				System.out.print(i+" ");;
		}
		m.close();
	}

}
