package StreamAPI;

import java.util.Arrays;
import java.util.List;

public class MAP {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
	            new Employee(101, "Alice", "HR", 3000, 3, "F"),
	            new Employee(102, "Bob", "IT", 8000, 8, "M"),
	            new Employee(103, "Charlie", "Finance", 7000, 7, "M"),
	            new Employee(104, "David", "IT", 12000, 10, "M"),
	            new Employee(105, "Eve", "Finance", 5000, 4, "F"),
	            new Employee(106, "Fiona", "HR", 4000, 5, "F"),
	            new Employee(107, "George", "IT", 10000, 9, "M"),
	            new Employee(108, "Hannah", "Finance", 6000, 6, "F")            );
		
		
		employees.stream().map(s->s.name.toUpperCase()).forEach(System.out::println);
		
	}

}


