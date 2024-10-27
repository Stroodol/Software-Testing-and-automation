package ContactService;

public class Contact {
	//class variables
	private final String contactID;
	private String firstName;
	private String lastName;
	private String phoneNumber;
	private String address;
	
	
	//constructor
	public Contact(String contactID, String firstName, String lastName,
			String phoneNumber, String address)
	{
		//make sure all of the variables are a valid length
		if (contactID == null || contactID.length() > 10) {
			throw new IllegalArgumentException("Invalid Contact ID");
		}
		if (firstName == null || firstName.length() > 10) {
			throw new IllegalArgumentException("Invalid First name");
		}
		if (lastName == null || lastName.length() > 10) {
			throw new IllegalArgumentException("Invalid Last Name");
		}
		if (phoneNumber == null || phoneNumber.length() != 10) {
			throw new IllegalArgumentException("Invalid Phonenumber");
		}
		if (address == null || address.length() > 30) {
			throw new IllegalArgumentException("Invalid Address");
		}
		
		this.contactID = contactID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.phoneNumber = phoneNumber;
		this.address = address;
	}
	
	//return contact id
	public String getContact() {
		return contactID;
	}
	
	//return first name
	public String getFirstName() {
		return firstName;
	}
	
	//return last name
	public String getLastName() {
		return lastName;
	}
	
	//return phone number
	public String getPhoneNumber() {
		return phoneNumber;
	}
	
	//return address
	public String getAddress() {
		return address;
	}
	
	//set first name
	public void setFirstName(String name) {
		firstName = name;
		return;
	}
	
	//set last name
	public void setLastName(String name) {
		lastName = name;
		return;
	}
	
	//set phone number
	public void setPhoneNumber(String number) {
		phoneNumber = number;
		return;
	}
	
	//set address
	public void setAddress(String address) {
		this.address = address; 
		return;
	}
}
