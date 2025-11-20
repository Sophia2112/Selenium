package inheritance;

public class build {
public static void main(String[] args) {
	testClass1 tc = new testClass1();
	tc.setup();
	tc.login();
	tc.signup();
	tc.close();
	
	tectClass2 td = new tectClass2();
	td.setup();
	td.login();
	td.signup();
	td.add_to_cart();
	td.remove();
	tc.close();
	
}
}
