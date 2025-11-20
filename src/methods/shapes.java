package methods;

public class shapes{
	
	public static void rectangle(int l, int b) {
		int area= l*b;
		System.out.println("area of rectange=" +area);
	}
	
	public static void square(int side) {
		int area= side*side;
		System.out.println("area of square=" +area);
	}
	
	public static void main(String[] args) {
		shapes.rectangle(20, 20);
		shapes.square(40);
		
		
	}
	

}
