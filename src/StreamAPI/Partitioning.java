package StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Partitioning {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> num = Arrays.asList(512,2,3,33,22,59,81,20,25);
		Map<Boolean,List<Integer>> numm= num.stream().collect(Collectors.partitioningBy(e->e%2==0));
		
//		Case 1:
//		numm.forEach((a,b)->{
//			if(a==false)
//				System.out.println(a+"  "+"Odd"+b);
//				else
//					System.out.println(a+"  "+"EVEN"+b);
//		});
		
	
//		Case 2:
			System.out.println("Even "+numm.get(true));
			System.out.println("Odd "+numm.get(false));
		
	
		

	}

}
