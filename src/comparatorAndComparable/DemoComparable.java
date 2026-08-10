package comparatorAndComparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// object Compare itself 
public  class DemoComparable implements Comparable<DemoComparable>{
	int id;
    String name;
    int salary;
    
    public DemoComparable(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
    
    

	@Override
	public String toString() {
		return "DemoComparable [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<DemoComparable> list = new ArrayList<DemoComparable>();

        list.add(new DemoComparable(1,"Sagar",20000));
        list.add(new DemoComparable(2,"Rahul",70000));
        list.add(new DemoComparable(3,"Amit",40000));
        
        System.out.println("List without sorting ");
        System.out.println("  ");
        for(DemoComparable s:list)
        System.out.println(s);
        
        Collections.sort(list);
        System.out.println("  ");
        System.out.println("List with sorting ");
        
        for(DemoComparable s:list)
            System.out.println(s);

	}


	@Override
	public int compareTo(DemoComparable o) {
		// TODO Auto-generated method stub
		if(this.salary>o.salary)
		return 1;
		else 
			return-1;
	}
	
//	@Override
//	public int compareTo(DemoComparable o) {
//		// TODO Auto-generated method stub
//		if(this.name.equals(o.name))
//		return 1;
//		else 
//			return-1;
//	}

	
}




