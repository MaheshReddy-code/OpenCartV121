package pageObjects;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class AccountRegisterPage extends BasePage{

	public AccountRegisterPage(WebDriver driver) {
		
		super(driver);	
	}
	

@FindBy(xpath="//input[@id='input-firstname']")
WebElement txtFirstName;

@FindBy(xpath="//input[@id='input-lastname']")
WebElement txtLastName;

@FindBy(xpath="//input[@id='input-email']")
WebElement txtEmail;

@FindBy(xpath="//input[@id='input-telephone']")
WebElement txtTel;

@FindBy(xpath="//input[@id='input-password']")
WebElement txtPassword;

@FindBy(xpath="//input[@id='input-confirm']")
WebElement txtConfirmPassword;

@FindBy(xpath="//input[@name='agree']")
WebElement chkdPolicy;

@FindBy(xpath="//input[@value='Continue']")
WebElement btnContinue;

@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
WebElement msgConfirmation;

public void setFirstName(String fname) {
	txtFirstName.sendKeys(fname);
}

public void setLastName(String lname) {
	txtLastName.sendKeys(lname);
}

public void setEmail(String email) {
	txtEmail.sendKeys(email);
}

public void setTelephone(String tel) {
	txtTel.sendKeys(tel);
}

public void setPassword(String pwd) {
	txtPassword.sendKeys(pwd);
}

public void setConfirmPassword(String pwd) {
	txtConfirmPassword.sendKeys(pwd);
}

public void setCheckPolicy() {
	chkdPolicy.click();
}

public void clickContinue() {
	//sol -1
	btnContinue.click();
	
	//sol -2
		//btnContinue.submit();;
	
//	sol -3
//	Actions act=new Actions(driver);
//	act.moveToElement(btnContinue).click().perform();
	
//	sol-4
	// wait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
	
//	sol-5
//	btnContinue.sendKeys(Keys.RETURN);
//	sol-6
//	 JavascriptExecutor js = (JavascriptExecutor) driver;
//     js.executeScript("arguments[0].click();", btnContinue);
}

public String getConfirmationMessage() {
	
	try {
		return (msgConfirmation.getText());
	}
	catch(Exception e) {
		return (e.getMessage());
	}
}
























}
