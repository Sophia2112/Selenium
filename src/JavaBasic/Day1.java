package JavaBasic;

import java.util.Scanner;

import methods.shapes;

public class Day1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub		
		int l = 20;
		int b = 10;
		System.out.println("Area of rectangle:" +l*b );
		
		double pi=3.14;
		int r=5;
		System.out.println("Area of circle="+ pi*r*r);
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter your name= ");
		        String name = sc.nextLine();  // <-- read and assign input here

		        System.out.println("Hello, " + name + "!");
		
		shapes.rectangle(30, 10);
		shapes.square(20);
		
	}

}

