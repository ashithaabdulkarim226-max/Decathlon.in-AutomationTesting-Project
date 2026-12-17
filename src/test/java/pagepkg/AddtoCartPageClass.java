package pagepkg;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddtoCartPageClass {
	
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/div/header/div[1]/div[1]/div/div/div/form/input")
	WebElement searchBar;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/main/div/div/div/div[2]/div[3]/div[1]/a/div/div/div[2]/div[1]/div[1]")
	WebElement productLink;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/main/main/article/div/aside/section[2]/section/div/button[2]")
	WebElement addTocart;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/main/main/article/div/aside/section[2]/section/div/button[2]/span")
	WebElement goTocart;
	
	@FindBy(xpath="/html/body/div[2]/main/div/div[1]/div[1]/div/div[5]/div[1]/div[2]/div/div[1]/div[2]/div[6]/div/div[2]/span")
	WebElement deliveryDate;
	
	public AddtoCartPageClass(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void searchProduct() throws InterruptedException
	{
		Thread.sleep(3000);
		searchBar.sendKeys("bottles",Keys.ENTER);
		Thread.sleep(3000);
	}
	
	public void addTocart()
	{
		productLink.click();
		addTocart.click();
	}
	
	public void goTocart() 
	{
		goTocart.click();
	}
	
	public boolean verifyDeliverydate()
	{
		return deliveryDate.isDisplayed();
		
	}
	public void printDate()
	{
	   System.out.println(deliveryDate);
	}

}
