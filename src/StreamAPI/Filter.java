package StreamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Filter {
	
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
		
		
//		If you want to store the values in LIST than only you need LIST declare 
//		else if you want to just do operations on Stream and print then directly you can write as CASE2
		
//		CASE 1:
		List <Employee> salaryGreaterThan=employees.stream().filter(n->n.salary>5000).collect(Collectors.toList());
		System.out.println("*********BY USING COLLECTORS STORING***********");
		salaryGreaterThan.forEach(System.out::println);
//   Case 2:
		System.out.println("*********WithOUT Storing ********************");
		employees.stream().filter(n->n.salary>5000).forEach(System.out::println);


	}

}





