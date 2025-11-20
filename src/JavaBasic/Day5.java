package JavaBasic;

import java.util.Scanner;

public class Day5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Switch
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter number for a day in a week=");
//		int v1=sc.nextInt();
//		switch(v1) {
//		case 1:
//				System.out.println("Monday");
//				break;
//		case 2: 
//			System.out.println("Tuesday");
//			break;
//		case 3:
//			System.out.println("Wednesay");
//			break;
//		case 4: 
//			System.out.println("Thursday");
//			break;
//		case 5:
//			System.out.println("Friday");
//			break;
//		case 6: 
//			System.out.println("Saturday");
//			
//			break;
//		case 8:
//			System.out.println("Sunday");
//			break;
//		default: 
//		System.out.println("Enter valid number");
//		}
		//loop
		  for(int i = 0; i <= 10; i++) { // rows
	            for(int j = 0; j <= i; j++) { // stars in each row
	                System.out.print(i+j);
	            }
	           // System.out.println(); // go to next line
}
	}
}