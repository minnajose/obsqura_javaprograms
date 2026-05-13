package singleinheritance;

public class ChildClass extends ParentClass {
	
	public void childMethod(){
		System.out.println("This is child method");
	}

	public static void main(String[] args) {
		
		ChildClass childClass = new ChildClass();
		childClass.childMethod();
		childClass.parentMethod();
	}

}
