package start.hw;

import java.util.Scanner;

public class UserInput {

	public static void main(String[] args) {
		
		//ClassName objectName = new ClassName (parameters) ;
		
		Scanner input = new Scanner(System.in);
		
		//user input:

		/*System.out.println("Please enter a number");
        int number = input.nextInt();
        System.out.println("Number: " + number);

        input.nextLine(); // buffer clear

        System.out.println("Please enter your name");
        String name = input.nextLine();
        System.out.println("Name: " + name);
       
        */
		
		//conditions:
		
		/* System.out.println("Enter first number:");
	        int num1 = input.nextInt();

	        System.out.println("Enter second number:");
	        int num2 = input.nextInt();

	        if (num1 > num2) {
	            System.out.println("First number is greater");
	        } 
	        else if (num1 < num2) {
	            System.out.println("Second number is greater");
	        } 
	        else {
	            System.out.println("Both numbers are equal");
	       }
	        */ 
		
		//string value check or compare:
		
		System.out.println("Please enter 1st text");
		String text1 = input.nextLine();

		System.out.println("Please enter 2nd text");
		String text2 = input.nextLine();

		if (text1.equals(text2)) {
		    System.out.println(text1 + " is exact same to " + text2);
		}
		else if (text1.equalsIgnoreCase(text2)) {
		    System.out.println(text1 + " is equal to " + text2);
		}
	        
	}

}
