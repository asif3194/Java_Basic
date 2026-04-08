package start.hw;

public class ObjectCalling extends Array{
	
	public void sum(int x, int y) {
		System.out.println("Summation: "+(x+y) );
	}
	
	public static void calculation(String condition, int x, int y) {

	    if (condition.equals("plus")) {
	        System.out.println("Summation: " + (x + y));
	    }
	    else if (condition.equals("minus")) {
	        System.out.println("Sub: " + (x - y));
	    }
	    else if (condition.equals("div")) {
	        System.out.println("Div: " + (x / y));
	    }

	}
	
	public void test() {
		calculation("div", 20, 10);
	}

	public static void main(String[] args) {
		
		ObjectCalling obj = new ObjectCalling();
		obj.sum(10, 30);
		
		calculation("minus", 30, 20);
		


	}

}
