package ContactService;

import java.util.ArrayList;

public class ContactService{

	//make array list to hold contacts
	ArrayList<Contact> contacts = new ArrayList<Contact>();
	
	//add contact
	public void addContact(String ID, String first, String last,
			String number, String address) {
		//create new contact
		Contact contact = new Contact(ID, first, last, number, address);
		//add new contact to array
		contacts.add(contact);
		
		return;
	}
	
	//delete contact
	public void deleteContact(String ID) {
		for (int i = 0; i < contacts.size(); i++) {
			String temp = contacts.get(i).getContact();

			if (temp.equals(ID)) {
				contacts.remove(i);
				return;
			}
		}
		return;
	}
	
	//update first name
	public void updateFirst(String ID, String name) {
		for (int i = 0; i < contacts.size(); i++) {
			String temp = contacts.get(i).getContact();

			if (temp.equals(ID)) {
				contacts.get(i).setFirstName(name);
				return;
			}
		}
		return;
	}
	
	//update last name
	public void updateLast(String ID, String name) {
		for (int i = 0; i < contacts.size(); i++) {
			String temp = contacts.get(i).getContact();

			if (temp.equals(ID)) {
				contacts.get(i).setLastName(name);
				return;
			}
		}
		return;
	}
	
	//update number
	public void updateNumber(String ID, String number) {
		for (int i = 0; i < contacts.size(); i++) {
			String temp = contacts.get(i).getContact();

			if (temp.equals(ID)) {
				contacts.get(i).setPhoneNumber(number);
				return;
			}
		}
		return;
	}
	
	//update address
	public void updateAddress(String ID, String address) {
		for (int i = 0; i < contacts.size(); i++) {
			String temp = contacts.get(i).getContact();

			if (temp.equals(ID)) {
				contacts.get(i).setAddress(address);
				return;
			}
		}
		return;
	}
	
}
