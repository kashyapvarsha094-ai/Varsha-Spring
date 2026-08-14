package seekho.spring.model;

public class Address {

	private int id;
	private String city, state;

	public Address() {
		super();
		
		System.out.println("Address.Address()");
		
		
		// TODO Auto-generated constructor stub
	}

	public Address(int id, String city, String state) {
		super();
		this.id = id;
		this.city = city;
		this.state = state;
		System.out.println("Address.Address(2)");
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
		System.out.println("Address.setState()");
	}

	@Override
	public String toString() {
		return "Address [id=" + id + ", city=" + city + ", state=" + state + "]";
	}
	
	
	

	
}
