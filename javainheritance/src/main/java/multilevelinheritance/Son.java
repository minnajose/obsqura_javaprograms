package multilevelinheritance;

public class Son extends Father {
	
	public void sonMethod() {
		System.out.println("This is son method");
	}

	public static void main(String[] args) {
		
		Son son = new Son();
		son.grandfatherMethod();
		son.fatherMethod("Jose");
		son.sonMethod();

	}

}
