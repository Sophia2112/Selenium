package methods;

public class dogProperties {
	public static void main(String[] args) {	
	dogBehaviour db = new dogBehaviour();
	System.out.println(db);
	System.out.println(db.tail);
	System.out.println(db.color);
	db.eat();
	db.walk();
	db.sleep();
	db.bark();
	}
}
