package testpkg;

import org.testng.Assert;
//import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.LoginPageClass;
import pagepkg.WishlistPageClass;

public class WishlistTestClass extends BaseClass {
	
	@Test
	public void wishList() throws InterruptedException
	{
		LoginPageClass ot=new LoginPageClass(driver);
		ot.getTologinPage();
		ot.enterEmail("maashitha7@gmail.com");
		ot.typeCodemanually();
		ot.clickVerify();
		ot.popupClose();
		
		WishlistPageClass of=new WishlistPageClass(driver);
		of.selectProduct();
		of.addToList();
		of.removePrduct();
		of.verifyWarningMsg();
		of.displayMsg();
		
		boolean isMsgDisplayed=of.verifyWarningMsg();
		Assert.assertTrue(isMsgDisplayed, "Warning message not displayed!");
	}

}
