package mcas;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import mcas.Mcas.State;

class McasTest {
	
	//Decision 1
	@Test
	void TTT1aTest() {
		
		Mcas mcas = new Mcas();
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		mcas.trim(false, false, 0);
		assertEquals(State.ARMED , mcas.getState());
	}

	@Test
	void TTF1bTest() {
		
		Mcas mcas = new Mcas();
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		mcas.trim(false, true, 0);
		assertEquals(State.INACTIVE , mcas.getState());
	}
	
	@Test
	void TFT1cTest() {
		Mcas mcas = new Mcas();
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		mcas.trim(true, false, 0);
		assertEquals(State.INACTIVE , mcas.getState());
	}

	@Test
	void FTT1eTest() {
		Mcas mcas = new Mcas();

		mcas.trim(false, false, 20); // making the state != INACTIVE i.e. ACTIVE
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		
		mcas.trim(false, false, 15);
		assertNotEquals(State.ARMED , mcas.getState());
	}
	
	//Decision 2
	@Test
	void TTT2aTest() {
		Mcas mcas = new Mcas();
		mcas.trim(false, false, 0); // making the state = armed
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		mcas.trim(true, true, 0); //setting autopilot and flapsdown to true
		assertEquals(State.INACTIVE , mcas.getState());
	}
	
	@Test
	void FTT2eTest() {
		//Infeasible test
	}
	
	//Decision 3
	
	@Test
	void TT3aTest() {
		Mcas mcas = new Mcas();
		McasTimer.isTimerSet = null; 
		mcas.trim(false, false, 0); // making the state = ARMED
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		Mcas.Command c = mcas.trim(false, false, 15); //AOA > threshold, keeping autopiloton and flapsdown to false to get the state = active
		assertEquals(Mcas.Command.DOWN, c); 
		assertEquals(State.ACTIVE , mcas.getState());
		assertEquals(true,McasTimer.isTimerSet);
	}
	
	@Test
	void TF3bTest() {
		Mcas mcas = new Mcas();
		McasTimer.isTimerSet = null;
		mcas.trim(false, false, 0); // state = ARMED
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		Mcas.Command c = mcas.trim(false, false, 11); //AOA < threshold, keeping autopiloton and flapsdown to false to get the state = active
		assertNotEquals(Mcas.Command.DOWN, c); 
		assertNotEquals(State.ACTIVE , mcas.getState());
		assertNotEquals(true,McasTimer.isTimerSet);
	}
	
	@Test
	void FT3cTest() {
		Mcas mcas = new Mcas(); //state != ARMED, safest starting state is INACTIVE
		McasTimer.isTimerSet = null;
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		Mcas.Command c = mcas.trim(false, true, 20);
		assertNotEquals(Mcas.Command.DOWN, c); 
		assertNotEquals(State.ACTIVE , mcas.getState());
		assertNotEquals(true,McasTimer.isTimerSet);
	}
	
	//Decision 4
	@Test
	void TTT4aTest() {
		Mcas mcas = new Mcas();
		mcas.trim(false, false, 20);// state = ACTIVE
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		mcas.trim(true, true, 20);
		assertEquals(State.INACTIVE , mcas.getState());
	}
	

	@Test
	void FTT4eTest() {
		//infeasible
	}
	
	
	//Decision 5
	@Test
	void TT5aTest() {
		Mcas mcas = new Mcas();
		
		mcas.trim(false, false, 10);// armed and AOA < threshold
		mcas.trim(false, false, 20); // active, aoa>threshold
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		mcas.trim(false,false, 6); //AOA <= threshold and passing false for autopiloton and flapsdown to avoid reaching to INACTIVE state.
		assertEquals(State.ARMED , mcas.getState());
	}
	
	@Test
	void TF5bTest() {
		Mcas mcas = new Mcas();
		
		mcas.trim(false, false, 20); // active, aoa>threshold
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		//Test start
		mcas.trim(false, false, 15); //aoa>threshold
		
		assertNotEquals(State.ARMED , mcas.getState());
	}
	
	@Test
	
	void FT5cTest() {
		Mcas mcas = new Mcas();
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = null;
		mcas.trim(true, true, 20); //starting state of MCAS is INACTIVE, AOA>threshold
		assertEquals(State.INACTIVE , mcas.getState());
	}
	
	@Test
	void TTT6aTest() {
		//System.out.println("starting test 6aTTT");
		McasTimer.isTimerSet = null;
		McasTimer.isExpiredDesiredValue = true; //setting this value so that timer.isExpired()will return true
		
		Mcas mcas = new Mcas();
		mcas.trim(false, false, 5);
		mcas.trim(false, false, 20); // ACTIVE state
		//Test start
		Mcas.Command c = mcas.trim(false, false, 20); //AOA >threshold
		
		assertEquals(Mcas.Command.DOWN, c);
		assertEquals(McasTimer.isTimerSet, true);
		
	}
	
	@Test
	void TTF6bTest() {
		McasTimer.isExpiredDesiredValue = false; //setting this value so that timer.isExpired()will return false
		Mcas mcas = new Mcas();
		mcas.trim(false, false, 5);
		mcas.trim(false, false, 20); // ACTIVE state
		McasTimer.isTimerSet = null;
		//Test start
		Mcas.Command c = mcas.trim(false, false, 20); //AOA >threshold
		 
		assertNotEquals(Mcas.Command.DOWN, c);
		assertNotEquals(McasTimer.isTimerSet, true);
	}
	
	@Test
	void TFT6cTest() {
		
		McasTimer.isExpiredDesiredValue = true; //setting this value so that timer.isExpired()will return true
		Mcas mcas = new Mcas();
		mcas.trim(false, false, 5);
		mcas.trim(false, false, 20); // ACTIVE state
		McasTimer.isTimerSet = null;
		//Test start
		Mcas.Command c = mcas.trim(false, false, 4); //AOA < threshold
		
		assertEquals(Mcas.Command.NONE, c);
		assertNotEquals(McasTimer.isTimerSet, true);
	}
	
	@Test
	void FTT6dTest() {
		//System.out.println("starting test 6dFTT");
		McasTimer.isTimerSet = null;
		Mcas mcas = new Mcas();// Starting state= INACTIVE
		//Test start
		Mcas.Command c =mcas.trim(true, true, 20); //INACTIVE && AOA > threshold
		McasTimer.isExpiredDesiredValue = true; //setting this value so that timer.isExpired()will return true
		
		assertEquals(Mcas.Command.NONE, c);
		assertNotEquals(McasTimer.isTimerSet, true);
	}
	
	
	
	

}
