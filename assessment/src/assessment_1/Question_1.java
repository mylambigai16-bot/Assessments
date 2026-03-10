/*1. In Lucky draw event, a group of peoples participate, each participant is given a 4-digit
random token starting from 1000 to 9999. Lucky draw is taken, a first prize of amount
of 10000 is given for the token number whose sum of digits equal to 7, second prize
amount of 5000 is given for the token number whose sum of digits is equal to 5, third
prize amount of 3000 is given for the token number whose sum of digits is equal to 3.
Sample Input and Output: (8 Marks)
No of Participants: 10
Token Number for 10 participants: [1234, 2345, 3456, 4567, 7891, 1000, 1200, 9999,
7777, 1224]
First Prize is to token: 7891
Second Prize is to token: 2345
Third Prize is to token: 1200*/
package assessment_1;
import java.util.*;
public class Question_1 {

	public static void main(String[] args) {
		Scanner m=new Scanner(System.in);
		System.out.println("Enter number of participants:");//No of participants
		int participants=m.nextInt();
		int[] arr=new int[participants];
		
		System.out.println("Token Number for"+ participants+" participants:");
		for(int i=0;i<participants;i++)  
			arr[i]=m.nextInt();
		
		int first = 0,second = 0,third = 0;
		for(int i=0;i<participants;i++) {
			int k=arr[i],sum=0,r,s = 0;
			while(k>0) {                //sum of digits
				r=k%10;
				sum=sum+r;
				k=k/10;
			}
		
			while(sum>9) {             //adding digits again to become as single digit
				int a=0;
				while(sum>0) {
					r=sum%10;
					a=a+r;
					sum=sum/10;
				}
				sum=a;
			}
			if(sum==7) {
				first = arr[i];      //First prize
			}
			else if(sum==5) {        //second prize
				second=arr[i];
			}
			else if(sum==3) {        //Third prize
				third=arr[i];
			}
		}
		System.out.println("First prize is to token "+first);
		System.out.println("Second prize is to token "+second);
		System.out.println("Third prize is to token "+third);
		m.close();
	}
	
}
