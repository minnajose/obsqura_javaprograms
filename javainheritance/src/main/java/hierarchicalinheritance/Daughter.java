package hierarchicalinheritance;

public class Daughter extends Father{

	public void daughterMethod(String str) {
		System.out.println("This is daughter method" + " " +str);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Daughter daughter = new Daughter();
		daughter.fatherMethod();
		daughter.daughterMethod("Minna");
		//daughter.sonMethod("Manu");
	}

}
