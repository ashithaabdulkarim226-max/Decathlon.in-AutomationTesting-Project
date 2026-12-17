package testpkg;


import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import basepkg.BaseClass;
import pagepkg.AddtoCartPageClass;
import pagepkg.LoginPageClass;

public class AddtoCartTestClass extends BaseClass {
	
	@Test
	public void addTocartMthd() throws InterruptedException
	{
		LoginPageClass login=new LoginPageClass(driver);
		login.getTologinPage();
		login.enterEmail("maashitha7@gmail.com");
		login.typeCodemanually();
		login.clickVerify();
		login.popupClose();
		
		AddtoCartPageClass cart=new AddtoCartPageClass(driver);
		cart.searchProduct();
		cart.addTocart();
		cart.goTocart();
		cart.verifyDeliverydate();
		
		
		SoftAssert sa=new SoftAssert();
		sa.assertTrue(cart.verifyDeliverydate(), "Expected delivery date is not available");
		sa.assertAll();
		
		
	}
	

}
