package comparatorAndComparable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collector;

import StreamAPI.Employee;


//External object compares two objects 
public class DemoComparator {
	
	

	public static void main(String[] args) {
		
		List<Integer> line = Arrays.asList(23,82,91,78,36);
		

        List<Employeetest> list = new ArrayList<Employeetest>();

        list.add(new Employeetest(1,"Sagar",50000));
        list.add(new Employeetest(2,"Rahul",70000));
        list.add(new Employeetest(3,"Amit",40000));
        
//        System.out.println("Sorted the Employee By Name Using Java8");
//       list.stream().sorted(Comparator.comparing(Employeetest::getName)).forEach(System.out::println);
      
        System.out.println("Sorted the Employee By Names");
		Collections.sort(list,new SortByName());
		for(Employeetest s:list) {
		System.out.println(s);}
		
	     System.out.println("Sorted the Employee By Salary");
			Collections.sort(list,new SortBysalary());
			for(Employeetest s:list) {
			System.out.println(s);}
		

       
    }
	}
	
//Is the Object which is comparing by other objects 
class Employeetest{
	int id;
    String name;
    int salary;
    
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public Employeetest(int id, String name, int salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employeetest [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
}



class SortByName implements Comparator<Employeetest>{

	@Override
	public int compare(Employeetest i, Employeetest j) {
		// TODO Auto-generated method stub
		//Here we used comparable method compareTo which is implements  in String Class 
		return i.name.compareTo(j.name);
	}
	
}

class SortBysalary implements Comparator<Employeetest>{
	@Override
	public int compare(Employeetest i, Employeetest j) {
		// TODO Auto-generated method stub
		if(i.salary>j.salary)
		return 1;
		else 
			return -1;
	}
}
