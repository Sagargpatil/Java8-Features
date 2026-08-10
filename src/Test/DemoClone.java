package Test;

public class DemoClone {
	
	public static void main(String[] args) throws Exception {

        Address addr = new Address("Pune");

        EmployeeClone  e1 = new EmployeeClone (1, addr);

        EmployeeClone  e2 = (EmployeeClone) e1.clone();

        e2.address.city= "Mumbai";

        System.out.println(e1.address.city);
    }
}

class Address{
	
	String city;

	public Address(String city) {
		super();
		this.city = city;
	}

}

class EmployeeClone implements Cloneable{
	
	int id;
	Address address;
	
	public EmployeeClone (int id, Address address) {
	
		this.id = id;
		this.address = address;
	}
	
	@Override 
	protected Object clone() throws CloneNotSupportedException{
		
		//For Deep copy it create new object new memory
//		EmployeeClone copy=  (EmployeeClone) super.clone();
//		copy.address = new Address(this.address.city);
//		return copy;
		
		//For Shallow copy it create copy but internally point to same object 
		return super.clone();
	}
	
}


