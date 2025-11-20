package JavaBasic;

import java.util.Scanner;

public class Day3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the login name=");
		String a= sc.nextLine();
		System.out.print("Enter the password=");
		String b= sc.nextLine();
		
		if(a.equals("sophia") && b.equals("123")){
		System.out.println("Login");		
		}
		else if(!a.equals("sophia") && b.equals("123")){
			System.out.println("Wrong username ");
		}
		else if(a.equals("sophia") && !b.equals("123")){
			System.out.println("Wrong password ");
		}
		else {
			System.out.println("Invalid");
		}
		sc.close();
	}
}
		

	
		