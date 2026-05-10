package stepDefs;

import baseClasses.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class HooksClass extends BaseTest {
	@Before
	public void setup() {
		testSetup("chrome");
	}
	
	 @After
	    public void testTear() {
	    	testTeardown();
	    }
	
}
