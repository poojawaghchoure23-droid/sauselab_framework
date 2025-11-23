package Helper_Attribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class enabled {
	
	@Test(enabled = false)
	public void Myntra()
	{
		Reporter.log("myntra executed",true);
		
	}
	@Test(enabled=false)
	public void Amazon() {
		
		Reporter.log("Amazon executed",true);
	}
	@Test(priority = 2)
	public void Mesho() {
		
		Reporter.log("Mesho executed",true);
	}


}
