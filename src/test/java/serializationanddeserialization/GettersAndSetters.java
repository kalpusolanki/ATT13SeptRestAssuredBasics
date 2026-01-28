package serializationanddeserialization;

public class GettersAndSetters {

	String name;
	Integer pincode;

//	public void setName(String name) {
//		this.name = name;
//	}
//
//	public String getName() {
//		return name;
//	}
//
//	public void setPincode(Integer pincode) {
//		this.pincode = pincode;
//	}
//
//	public Integer getPincode() {
//		return pincode;
//	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getPincode() {
		return pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}

	public static void main(String[] args) {
		GettersAndSetters gs = new GettersAndSetters();

		gs.setName("Pune");

		String nameValue = gs.getName();

		System.out.println(nameValue);
	}

}
