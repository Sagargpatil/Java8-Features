package LambdaExpression;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ForeEachLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> cities = Arrays.asList("Delhi", "Mumbai", "Pune");
		cities.forEach(city -> System.out.println(city));
		
		List<String> update = cities.stream().map(city->city.toUpperCase()).collect(Collectors.toList());
		System.out.println(update);

		

	}

}
