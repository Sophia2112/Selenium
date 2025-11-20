package JavaBasic;

import java.util.Scanner;

public class Day4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number for a=");
		int a=sc.nextInt();
		System.out.print("Enter the number for b=");
		int b=sc.nextInt();
		String opr =" + ";
		if (opr.equals("+")) {
			int sum= a+b;
			System.out.println("Sum of a+b=");
		}
		else if (opr.equals("-")) {
			int sub= a-b;
			System.out.println("Sub of a-b=");
		}
		else if (opr.equals("/")) {
			int div= a/b;
			System.out.println("Dev of a/b=");
		}
		else if (opr.equals("*")) {
			int mul= a*b;
			System.out.println("Sum of a*b=");
		}
		else {
			System.out.println("NO operation made");

	}
}

}


