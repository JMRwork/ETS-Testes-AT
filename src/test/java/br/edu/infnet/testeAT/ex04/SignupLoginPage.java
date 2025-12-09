package br.edu.infnet.testeAT.ex04;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignupLoginPage {
	private WebDriver driver;

    @FindBy(xpath = "//input[@data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@data-qa='signup-name']")
    private WebElement signupNameInput;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement signupEmailInput;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(xpath = "//p[contains(text(), 'Your email or password is incorrect!')]")
    private WebElement loginErrorMessage;

    @FindBy(xpath = "//p[contains(text(), 'Email Address already exist!')]")
    private WebElement signupErrorMessage;

    public SignupLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public SignupLoginPage setLoginEmail(String email) {
        loginEmailInput.sendKeys(email);
        return this;
    }

    public SignupLoginPage setLoginPassword(String password) {
        loginPasswordInput.sendKeys(password);
        return this;
    }

    public SignupLoginPage clickLoginButton() {
        loginButton.click();
        return this;
    }

    public SignupLoginPage setSignupName(String name) {
        signupNameInput.sendKeys(name);
        return this;
    }

    public SignupLoginPage setSignupEmail(String email) {
        signupEmailInput.sendKeys(email);
        return this;
    }

    public SignupLoginPage clickSignupButton() {
        signupButton.click();
        return this;
    }

    public String getLoginErrorMessage() {
        return loginErrorMessage.getText();
    }

    public String getSignupErrorMessage() {
        return signupErrorMessage.getText();
    }

    public HomePage login(String email, String password) {
        setLoginEmail(email);
        setLoginPassword(password);
        clickLoginButton();
        return new HomePage(driver);
    }

    public AccountCreationPage signup(String name, String email) {
        setSignupName(name);
        setSignupEmail(email);
        clickSignupButton();
        return new AccountCreationPage(driver);
    }
}
