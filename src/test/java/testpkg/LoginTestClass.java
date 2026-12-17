package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.LoginPageClass;

public class LoginTestClass extends BaseClass {
	
	@Test
	public void loginMethod() throws InterruptedException
	{
		LoginPageClass log=new LoginPageClass(driver);
		log.getTologinPage();
		log.enterEmail("maashitha7@gmail.com");
		log.typeCodemanually();
		log.clickVerify();
		log.popupClose();
		
	}

}
