package FibonacciSeries;

import java.util.stream.Stream;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]})
	      .limit(20)
	      .map(f -> f[0])
	      .forEach(System.out::println);

	}

}
