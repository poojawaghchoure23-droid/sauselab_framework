package Helper_Attribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class dependsOn {

	
	@Test(enabled = true)
	public void CreateAccount()
	{
		Reporter.log("account created",true);
		
	}
	@Test(dependsOnMethods = "CreateAccount")
	public void EditAccount() {
		
		Reporter.log("edit account",true);
	}
	@Test(dependsOnMethods = "CreateAccount")
	public void DeleteAccount()
	{
		Reporter.log("account deleted",true);
	}

	
	
	
}
