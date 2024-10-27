package ContactService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
	ContactService service = new ContactService();
	
	@Test
	//check that the contact was added to the array
	void testAddContact() {
		service.addContact("UniqueID12","First","Last","0123456789","Address");
		assertTrue(service.contacts.size() == 1);
	}
	@Test
	//test that the first name is updated
	void testUpdateFirst() {
		service.addContact("UniqueID12","First","Last","0123456789","Address");
		service.updateFirst("UniqueID12", "First2");
		assertTrue(service.contacts.get(0).getFirstName().equals("First2"));
	}
	@Test
	//test that the last name is updated
	void testUpdateLast() {
		service.addContact("UniqueID12","First","Last","0123456789","Address");
		service.updateLast("UniqueID12", "Last2");
		assertTrue(service.contacts.get(0).getLastName().equals("Last2"));
	}
	@Test
	//test that the phone number is updated
	void testUpdateNumber() {
		service.addContact("UniqueID12","First","Last","0123456789","Address");
		service.updateNumber("UniqueID12", "1123456789");
		assertTrue(service.contacts.get(0).getPhoneNumber().equals("1123456789"));
	}
	@Test
	//test that the address is updated
	void testUpdateAddress() {
		service.addContact("UniqueID12","First","Last","0123456789","Address");
		service.updateAddress("UniqueID12", "Address123");
		assertTrue(service.contacts.get(0).getAddress().equals("Address123"));
	}
	@Test
	//test that the contact is deleted
	void testDeleteContact() {
		service.addContact("UniqueID12","First","Last","0123456789","Address");
		service.deleteContact("UniqueID12");
		assertTrue(service.contacts.size() == 0);
	}
}
