package CombinationOfNumbers;

import java.time.LocalDate;
import java.time.Period;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SumCombinations {

	public static void main(String[] args) {
		int[] arr = { 101, 502, 13, 34, 115 };
		List<Integer> num = Arrays.stream(arr).boxed().toList();
		
	IntStream.range(0, num.size())
	    .boxed()
	    .flatMap(i -> IntStream.range(i + 1, num.size())
	            .filter(j -> num.get(i) + num.get(j) > 4)
	            .mapToObj(j -> num.get(i) + " + " + num.get(j))
	    )
	    .forEach(System.out::println);
		
		long count = IntStream.range(0, arr.length).boxed().flatMap(i -> IntStream.range(i + 1, arr.length)
				.filter(j -> arr[i] + arr[j] > 4).mapToObj(j -> new int[] { arr[i], arr[j] })).count();

		System.out.println("Number of combinations: " + count);
	}

}
