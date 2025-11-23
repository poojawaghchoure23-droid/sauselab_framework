package Helper_Attribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {

	
	@Test(priority = 3)
	public void Myntra()
	{
		Reporter.log("myntra executed",true);
		
	}
	@Test(priority = -1)
	public void Amazon() {
		
		Reporter.log("Amazon executed",true);
	}
	@Test(priority = 2)
	public void Mesho() {
		
		Reporter.log("Mesho executed",true);
	}
	@Test(priority = 1)
	public void Swiggy() {
		Reporter.log("siggy exected",true);
	}
	@Test
	public void Bigbasket() {
		Reporter.log("bigbasket",true);
	}
}
