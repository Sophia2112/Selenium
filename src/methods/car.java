package methods;

public class car {
	
	public static void drive(int speed) {
		int a= speed;
		System.out.println("The speed of car=" +a);
	}
	
	
	public static void drive(double acceleration) {
		double a= acceleration;
		System.out.println("The acceleration of car=" +a);
	}
	
	public static void main(String[] args) {
		car.drive(90);
		car.drive(5.569);
	}
	

}
