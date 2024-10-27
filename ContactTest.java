package ContactService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


class ContactTest {

	@Test
	//test that the new contact is being made
	void testContact() {
		Contact contact = new Contact("UniqueID12","First","Last",
				"0123456789","Address");
		assertTrue(contact.getContact().equals("UniqueID12"));
		assertTrue(contact.getFirstName().equals("First"));
		assertTrue(contact.getLastName().equals("Last"));
		assertTrue(contact.getPhoneNumber().equals("0123456789"));
		assertTrue(contact.getAddress().equals("Address"));
	}
	
	@Test
	//test that the illegal arguments are being thrown
	void testContactServiceToLong() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> {
		Contact contact = new Contact("UniqueID123","First","Last",
				"0123456789","Address");
		});
		
	}

}
