package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPageClass {
	
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div[1]/div[1]/div/header/div[1]/div[2]/div/div/a")
	WebElement profileBtn;
	
	@FindBy(id="input-email")
	WebElement mailidField;
	
	@FindBy(id="lookup-btn")
	WebElement nxtBtn;
	
	@FindBy(css="input[id^='input-']")
	 List<WebElement> verificationCodeFields;
	
	@FindBy(xpath="//*[@id=\"form-verification-code\"]/div/button[1]")
	WebElement nxtBtn2;
	
	@FindBy(id="wzrk-cancel")
	WebElement popupCancel;
	
	
	public LoginPageClass(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void getTologinPage() throws InterruptedException
	{
		profileBtn.click();
		Thread.sleep(3000);
	}
	
	public void enterEmail(String email)
	{
		mailidField.sendKeys(email);
		nxtBtn.click();
	}
	
	public void typeCodemanually()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofMinutes(1));
		wait.until(ExpectedConditions.visibilityOfAllElements(verificationCodeFields));
	 	wait.until(d ->verificationCodeFields.stream().allMatch(field -> 
		{
			String value=field.getDomProperty("value");
			return value !=null && value.length()==1;
		}));
	}
	
	public void clickVerify()
	{
		nxtBtn2.click();
	}
	
	public void popupClose() throws InterruptedException
	{
		Thread.sleep(3000);
		popupCancel.click();
	}
	
	
}
