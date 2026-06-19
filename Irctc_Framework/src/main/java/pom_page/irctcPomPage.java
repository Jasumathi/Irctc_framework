package pom_page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class irctcPomPage {
	WebDriver driver;
	public irctcPomPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(id = "userName")
	private WebElement userName;
	
	@FindBy(id = "fullName")
	private WebElement fullName;
	
	@FindBy(id = "usrPwd")
	private WebElement pwd;
	
	@FindBy(id = "cnfUsrPwd")
	private WebElement cnfpwd;
	
	@FindBy(id = "email")
	private WebElement email;
	
	@FindBy(id = "mobile")
	private WebElement mobileNo;
	
	@FindBy(xpath = "//button[.='Submit']")
	private WebElement registerbtn;

	public WebElement getUserName() {
		return userName;
	}

	public WebElement getFullName() {
		return fullName;
	}

	public WebElement getPwd() {
		return pwd;
	}

	public WebElement getCnfpwd() {
		return cnfpwd;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getMobileNo() {
		return mobileNo;
	}

	public WebElement getRegisterbtn() {
		return registerbtn;
	}
	public void RegisterMethod(String un, String fn, String pwd, String cnfpwd, String email, long mNo) {
		getUserName().sendKeys(un);
		getFullName().sendKeys(fn);
		getPwd().sendKeys(pwd);
		getCnfpwd().sendKeys(cnfpwd);
		getEmail().sendKeys(email);
		//getMobileNo().sendKeys(mNo);
		getRegisterbtn().click();
		
	}
	}

