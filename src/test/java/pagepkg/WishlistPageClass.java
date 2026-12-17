package pagepkg;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class WishlistPageClass {

	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/div/header/div[2]/nav/div/nav/div[3]/span")
	WebElement womenLink;
	
	@FindBy(xpath="//a[@href='/c/women-t-shirts-17014']")
	WebElement tshirtLink;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/main/div/div[2]/div[3]/div[2]/div[4]/div[2]/a/div/div/div[2]/div[1]/div[1]")
	WebElement productLink;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/main/main/article/div/aside/section[3]/fieldset/ul/li[1]/button/span")
	WebElement sizeSelect;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/main/main/article/div/aside/section[4]/section/div/button[1]")
	WebElement addTowishlist;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/div[1]/header/div[1]/div[2]/a[3]")
	WebElement viewWishlst;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/main/div/div/div[2]/div/div/button")
	WebElement removeBtn;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/main/div/div/div/p[1]")
	WebElement warningMsg;
	
	public WishlistPageClass(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void selectProduct() throws InterruptedException
	{
		Actions ob=new Actions(driver);
		ob.moveToElement(womenLink).perform();
		tshirtLink.click();
		Thread.sleep(3000);
		productLink.click();
	}
	
	public void addToList() throws InterruptedException
	{
		Actions ob=new Actions(driver);
		ob.scrollByAmount(0,400).perform();
		sizeSelect.click();
		Thread.sleep(4000);
		addTowishlist.click();
	}
	
	public void removePrduct() throws InterruptedException
	{
		Thread.sleep(3000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(viewWishlst));
		viewWishlst.click();
		wait.until(ExpectedConditions.visibilityOf(removeBtn)).click();
	}
	
	public boolean verifyWarningMsg()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(warningMsg));
		return warningMsg.isDisplayed();
	}
	
	public void displayMsg()
	{
	  String status=warningMsg.getText();
	  System.out.println("Warning message :" + status);
	}	
	
}
