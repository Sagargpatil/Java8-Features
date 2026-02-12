package FunctionalInterface;

public class FunInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c=(a,b)->a+b;
		System.out.println(c.add(10, 35));

	}

}

@FunctionalInterface
interface Calculator{
	
	int add(int a,int b);
}
