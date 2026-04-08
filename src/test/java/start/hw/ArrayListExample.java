package start.hw;

import java.util.ArrayList;

public class ArrayListExample {

	public static void main(String[] args) {
		
		ArrayList<Integer> numbers = new ArrayList<>();
		
		System.out.println(numbers);
		System.out.println(numbers.size());
		
		numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
       
        numbers.remove(1);   
        System.out.println(numbers);
		System.out.println(numbers.size());
		System.out.println(numbers.get(2)); 

		for (int i = 0; i < numbers.size(); i++) {
            System.out.println(numbers.get(i));
        }
		
		numbers.clear();
		System.out.println(numbers);
		System.out.println(numbers.size());
	}
	

}
