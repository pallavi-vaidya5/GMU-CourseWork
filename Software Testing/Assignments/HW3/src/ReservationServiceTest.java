import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ReservationServiceTest {

	@Test
	//When age >=55
	void testRealRankingServiceAgeGreaterthan55() {
		
		ReservationService reserveObj = new ReservationService();
		RankingService real = new RealRankingService();
		reserveObj.setRankingService(real);
		
		Customer cust = new Customer(61, "John");
		reserveObj.reserve(cust);
		assertEquals("Group1", cust.boardingGroup);
		
	
	}
	@Test
	//When age <55
	void testRealRankingServiceAgeLessthan55() {
		
		ReservationService reserveObj = new ReservationService();
		RankingService real = new RealRankingService();
		reserveObj.setRankingService(real);
		
		
		Customer cust1 = new Customer(20, "Alina");
		reserveObj.reserve(cust1);
		assertEquals("Group2", cust1.boardingGroup);
		
	
	}
	
	@Test
	//When name != Harry potter characters
	void testFakeRankingServiceOtherThanHarryPotterCharacters() {
		
		ReservationService reserveObj = new ReservationService();
		RankingService fake = new FakeRankingService();
		reserveObj.setRankingService(fake);
		
		Customer cust3 = new Customer(61, "John");
		reserveObj.reserve(cust3);
		assertEquals("Group2", cust3.boardingGroup);
		
	}
	@Test
	//When name= one of the names in the Harry potter characters
	void testFakeRankingServiceHarryPotterCharacters() {
		
		ReservationService reserveObj = new ReservationService();
		RankingService fake = new FakeRankingService();
		reserveObj.setRankingService(fake);
		
		
		Customer cust4 = new Customer(20, "Harry Potter");
		reserveObj.reserve(cust4);
		assertEquals("Group1", cust4.boardingGroup); 
		
	}

}
