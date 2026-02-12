package LambdaExpression;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class LambdaExpression {

	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		Sort a List Using Lambda
		List<String> names = Arrays.asList("John", "Adam", "Steve", "Bob");
		List<Integer> num=Arrays.asList(2,14,1,26,47,83,21,44,89);
		
	

		names.sort((a,b)->a.compareTo(b));
		num.sort((a,b)->a.compareTo(b));
		System.out.println(names);
		System.out.println(num);
		
		
//		FIND EVEN NUMBER USING LAMBDA AND STREAM
		
		List<Integer> even = num.stream().filter(n->n%2==0).collect(Collectors.toList());
		System.out.println(even);
		
//		Convert List of Strings to Uppercase
		
		List<String> upper = names.stream().map(s->s.toUpperCase()).collect(Collectors.toList());
		System.out.println(upper);
		
//		Max Number from List
		
		//BY Using Method reference
		
		int max = num.stream().reduce(Integer::max).get();  
		System.out.println("Max find by method reference  "+ max);

		
//		By Using regular way
		
		int maxnum = num.stream().reduce((a,b)->Integer.max(a,b)).get();  
		System.out.println("Max find by without method reference  "+ maxnum);
		
//		MIN Number From List
		
//		By Using regular way
		
		int min = num.stream().reduce((a,b)->Integer.min(a,b)).get();  
		System.out.println("MIN find by without method reference  "+ min);
		
		

	}

}
