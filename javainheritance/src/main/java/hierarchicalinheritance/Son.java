package hierarchicalinheritance;

public class Son extends Father{
	
	public void sonMethod(String name) {
		System.out.println("This is son method" + " " +name);
	}
	
	public static void main(String[] args) {
		Son son = new Son();
		son.fatherMethod();
		son.sonMethod("Manu");

	}

}
