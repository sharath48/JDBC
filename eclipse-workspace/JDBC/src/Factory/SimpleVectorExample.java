package Factory;

import java.util.Vector;

public class SimpleVectorExample {
	public static void main(String[] args) {
		Vector<String> names = new Vector<>();
		names.add("Krishna");
		names.add("Zameer");
		names.add("Ravi");
		
		System.out.println("Names in the vector: " + names);		//Printing all elements
		
		System.out.println("Element at index 1: " + names.get(1));	//Accessing element at index 1
		
		names.remove("Ravi");										//Removing element
		System.out.println("After removing Ravi: " + names);
		
		System.out.println("Iterating over Vector: ");				//Iterating through elements
		for (String name : names) {
			System.out.println(name);
		}
	}
}