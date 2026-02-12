package StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class SortBY {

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
		
		List<Integer> num = Arrays.asList(1,5,2,88,12);
		
		List<Integer> numm=num.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(numm);
		
		employees.stream().sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
        .forEach(System.out::println);
		employees.stream().map(s->s.name.toUpperCase()).forEach(System.out::println);
//		Compares using one field.

		//Comparator<Employee> c = Comparator.comparingDouble(Employee::getSalary);
	Map<Object, Optional<Employee>> rep = employees.stream().collect(Collectors.groupingBy(e->e.getDepartment(),
			Collectors.maxBy(Comparator.comparingDouble(e->e.salary))));
	rep.forEach(((a,b)->System.out.println(a+" "+b)));


	}

}
