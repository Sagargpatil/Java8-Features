package StreamAPI;

public class Employee {

	int id;
    String name;
    String department;
    public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public int getYearsOfExperience() {
		return yearsOfExperience;
	}

	public void setYearsOfExperience(int yearsOfExperience) {
		this.yearsOfExperience = yearsOfExperience;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	double salary;
    int yearsOfExperience;
    String gender;




    Employee(int id, String name, String department, double salary, int yearsOfExperience, String gender) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.yearsOfExperience = yearsOfExperience;
        this.gender = gender;
    }

    @Override
    public String toString() {
        return String.format("%s (%s, %.2f, %d yrs, %s)", 
            name, department, salary, yearsOfExperience, gender);
    }
}
