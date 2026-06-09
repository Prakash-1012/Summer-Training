
public class overloading {

	void printData(String name) {
		System.out.println(name);
	}
	void printData(int age) {
		System.out.println(age);
	}

	
	public static void main(String[] args) {
		overloading u1=new overloading();
		u1.printData("prakash");
		u1.printData(19);
	}
	
}
