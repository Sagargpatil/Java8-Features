package Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Account {

	public static void main(String[] args) {

		Employee employee = new Employee();
		Employee emp1 = new Employee(1,"Sagar");
		Employee emp2 = new Employee(1,"Sagar");
		
		System.out.println(emp1.equals(emp2));
		
		String s1="Sagar";
		Map<Integer,Integer> num ;
		
		
		
		Test1 test1=new Test1();
		test1.start();

		Test2 test2=new Test2();
		test2.run();

//		String str = "xxxaazzvvvbcceea";
//
//		String str1 = "Sagar patil Sagar patil hari vithal namo om krishna";
//		//Find Frequency of Words and Characters from respective given Strings 
//		str1.toLowerCase();
//		String[] words = str1.split(" ");
//
//		Map<String, Integer> dupWord = new HashMap();
//
//		for (String ss : words) {
//			dupWord.put(ss, dupWord.getOrDefault(ss, 0) + 1);
//		}
//
//		System.out.println(dupWord);
//
//		Map<String, Long> dupWords = Arrays.stream(str1.split(" "))
//				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//		dupWords.forEach((a, b) -> {
//			if (b > 1) {
//				System.out.println(a + " " + b);
//			}
//		});
//		char[] ch = str.toCharArray();
//
//		Map<Character, Long> freqchar = str.chars().mapToObj(c -> (char) c)
//				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//		freqchar.forEach((a, b) -> System.out.println(a + " " + b));
//		
		for(int i = 0; i < employee.name.size(); i++) {
		    String name = employee.name.get(i);
		    int sal = employee.salary.get(i);
		    List<String> phones = employee.phone.get(i);

		    System.out.println("Name : " + name +
		                       " Salary : " + sal +
		                       " Phones : " + phones);
		}

//		System.out.println("Employees" + employee.phone);
//
//		employee.addPhoneNumber("Sagar", "9874563829");
//		employee.addPhoneNumber("Sagar", "7394932568");
//		employee.addPhoneNumber("Sagar", "6543789032");
//		employee.addPhoneNumber("Sagar", "9825621098");
//
//		employee.addPhoneNumber("Deva", "9874563829");
//		employee.addPhoneNumber("Deva", "7394932568");
//		employee.addPhoneNumber("Deva", "6543789032");
//		employee.addPhoneNumber("Deva", "9825621098");
//
////		System.out.println("Sagar   " + employee.getPhoneNumbers("Sagar"));
////		System.out.println("Deva   " + employee.getPhoneNumbers("Deva"));
//		employee.getAll();
	
	}

}

class Test1 extends Thread{
	
	public void run() {
		System.out.println("I am in test 1");
	}
}

class Test2 implements Runnable{
	public void run() {
		System.out.println("I am in test 2");
	}
}

class Employee {
	
	int id;
	String naaw;
	

	// Get One Employee Multiple Phone Numbers ----Starting

	public Employee(int id, String naaw) {
		super();
		this.id = id;
		this.naaw = naaw;
	}

	public Employee() {
		
	}
	private static Map<String, List<String>> personPhoneMap = new HashMap();

	public static void addPhoneNumber(String name, String number) {
		personPhoneMap.computeIfAbsent(name, k -> new ArrayList<>()).add(number);
	}

	public static List<String> getPhoneNumbers(String name) {
		return personPhoneMap.getOrDefault(name, new ArrayList<>());
	}
	
	public static void  getAll() {
		
		for(Map.Entry<String, List<String>> entry : personPhoneMap.entrySet() ) {
			System.out.println(entry.getKey()+"  "+entry.getValue());
		}
	}

	// Ending of major methods

	List<String> name = Arrays.asList("Sagar", "Shubham", "Krishna");
	List<Integer> salary = Arrays.asList(56000, 23400, 78000);
	List<List<String>> phone = Arrays.asList(Arrays.asList("9834254367", "87559304560"),Arrays.asList( "984566557", "9823432345"),Arrays.asList("9845642354","9843568723") );

}
