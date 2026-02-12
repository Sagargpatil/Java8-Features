package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class GroupBy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Sagar";
		String str1 = "I love Java and I love coding";
		List<Employee> employees = Arrays.asList(new Employee(101, "Alice", "HR", 3000, 3, "F"),
				new Employee(102, "Bob", "IT", 8000, 8, "M"), new Employee(103, "Charlie", "Finance", 7000, 7, "M"),
				new Employee(104, "David", "IT", 12000, 10, "M"), new Employee(105, "Eve", "Finance", 5000, 4, "F"),
				new Employee(106, "Fiona", "HR", 4000, 5, "F"), new Employee(107, "George", "IT", 10000, 9, "M"),
				new Employee(108, "Hannah", "Finance", 6000, 6, "F")

		);
		System.out.println(
				"\n**************************************Filter By Gender the given Data ****************************************");
		
		Map<String, List<Employee>> emp = employees.stream().collect(Collectors.groupingBy(e -> e.gender));
		emp.forEach((dept, list) -> System.out.println(dept + " -> " + list));
		
		System.out.println(
				"\n**************************************. Count of Employees by Gender ****************************************");
		Map<String, Long> gen = employees.stream().collect(Collectors.groupingBy(e -> e.gender,Collectors.counting()));
		gen.forEach((gender, count) -> System.out.println(gender + " -> " + count));
		
	

		System.out.println(
				"\n************************************FIND Frequency OF Character Using Stream************************");
		System.out.println(" ");

		Map<Character, Long> count = str.chars() // Stream of int (Unicode values)
										.mapToObj(c -> (char) c) // Convert int to Character
										.collect(Collectors.groupingBy( // Group characters
										 Function.identity(), // Use the character itself as key
										 Collectors.counting() // Count how many times it appears
				));

		count.forEach((e, d) -> System.out.println(e + " -> " + d));

		System.out.println(
				"\n************************************FIND Frequency OF Word Using Stream************************");


		Map<String, Long> wordCount = Arrays.stream(str1.split(" "))
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		wordCount.forEach((e, d) -> System.out.println(e + "  " + d));

		System.out.println(
				"\n************************************FIND Frequency OF Word Without Stream************************");
//		System.out.println(" ");

		Map<String, Integer> word = new HashMap<>();

		String[] arrStr = str1.split(" ");

		for (String s : arrStr) {
			word.put(s, word.getOrDefault(s, 0) + 1);
		}

		System.out.println(word);
		
		System.out.println(
				"\n************************************ Average Salary by Department************************");

		System.out.println("\nAverage salary by department:");
		Map<String, Double> avgSalaryByDept = employees.stream()
		    .collect(Collectors.groupingBy(e -> e.department,
		        Collectors.averagingDouble(e -> e.salary)));

		avgSalaryByDept.forEach((dept, avg) ->
		    System.out.println(dept + " -> " + avg));
		
		System.out.println(
				"\n************************************ Highest Paid Employee in Each Department************************");
		
		Map<String,Optional<Employee>> highSalary=employees.stream()
				.collect(Collectors.groupingBy(e->e.department,Collectors.maxBy(Comparator.comparingDouble(e -> e.salary))));
		
		highSalary.forEach((dep,sal)->System.out.println(dep+"  "+sal));

	}

}
