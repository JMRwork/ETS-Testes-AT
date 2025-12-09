package br.edu.infnet.testeAT.ex04;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	private WebDriver driver;

	@FindBy(xpath = "//a[contains(text(), 'Signup / Login')]")
	private WebElement signupLoginPage;
	
    @FindBy(xpath = "//a[contains(text(), 'Logged in as')]")
    private WebElement loggedInAsText;

    @FindBy(xpath = "//a[contains(text(), 'Logout')]")
    private WebElement logoutLink;

    @FindBy(xpath = "//a[contains(text(), 'Delete Account')]")
    private WebElement deleteLink;
    
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public SignupLoginPage clickSignupLogin() {
    	signupLoginPage.click();
    	return new SignupLoginPage(driver);
    }
    
    public AccountDeletedPage clickDeleteAccount() {
    	deleteLink.click();
    	return new AccountDeletedPage(driver);
    }
    
    public String getLoggedInAsText() {
    	return loggedInAsText.getText();
    }

    public HomePage clickLogout() {
        logoutLink.click();
        return this;
    }

    public boolean isLoggedIn() {
        return loggedInAsText.isDisplayed();
    }

	public boolean getSignupLoginEnabled() {
		return signupLoginPage.isDisplayed();
		
	}
}
