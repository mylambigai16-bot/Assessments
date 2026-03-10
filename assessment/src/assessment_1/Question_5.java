/*5. A teacher is collecting test scores from students for a final exam. The teacher enters
the scores of each student one by one. The input stops when the teacher enters a
negative number. The teacher wants to process the scores using a function based on
certain conditions: (10 Marks)
• Replace the score with 0 if it is even.
• Replace the score with 1 if it is odd.
• Replace the score with 2 if it is divisible by 8.
• Replace the score with 3 if it ends with the digit 3.
• Replace the score with 4 if it is divisible by 9.
• If multiple rules apply to a number, the teacher wants to use the rule that replaces
it with the highest number.
The teacher then wants to see the original scores and the modified scores for further
analysis.
Sample Input: Enter the scores (enter a negative number to stop input):
45 28 65 91 33 40 72 63 -1
Sample Output: Scores before processing:
45 28 65 91 33 40 72 63
Scores after processing:
4 0 1 1 3 0 2 4 */
package assessment_1;

import java.util.*;

public class Question_5 {

	public static void main(String[] args) {
		Scanner m = new Scanner(System.in);
		int[] arr = new int[100];
		int count = 0;
		System.out.println("Enter the scores:");

		while(true) {
			int num = m.nextInt();
			if(num < 0)
				break;
			arr[count++] = num;
		}
		System.out.println("Scores before procssing:");
		for (int i = 0; i < count; i++)
			System.out.print(arr[i] + " ");
		
		for (int i = 0; i < count; i++) {
			if (arr[i] % 9 == 0)
				arr[i] = 4;
			else if (arr[i] % 10 == 3)
				arr[i] = 3;
			else if (arr[i] % 8 == 0)
				arr[i] = 2;
			else if (arr[i] % 2 != 0)
				arr[i] = 1;
			else if (arr[i] % 2 == 0)
				arr[i] = 0;
			else
				arr[i] = 0;

		}
		System.out.println();
		System.out.println("Scores after processing:");
		for (int i = 0; i < count; i++)
			System.out.print(arr[i] + " ");
		m.close();
	}

}
