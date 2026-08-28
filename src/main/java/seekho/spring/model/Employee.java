package seekho.spring.model;


public class Employee {
// primitive and string based dependency
	private int id;
	private String name, gender;
	// Dependent object based dependency
	private Address address;
	
	public Employee() {
		super();

		// TODO Auto-generated constructo
		System.out.println("Employee.Employee()");

	}
	
	public Employee(int id, String name, String gender, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.address = address;
		System.out.println("Employee.Employee(3)");
	}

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






	public String getGender() {
		return gender;
	}






	public void setGender(String gender) {
		this.gender = gender;
	}






	public Address getAddress() {
		return address;
	}






	public void setAddress(Address address) {
		this.address = address;
	}






	@Override
	public String toString() {
		
	
		return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", address=" + address + "]";
	}
//Collection dependency
	
}
	
		
	
	
