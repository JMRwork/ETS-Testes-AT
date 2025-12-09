package br.edu.infnet.testeAT.ex04;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountDeletedPage {
	private WebDriver driver;

    @FindBy(xpath = "//h2[@data-qa='account-deleted']")
    private WebElement accountDeletedMessage;

    @FindBy(xpath = "//a[@data-qa='continue-button']")
    private WebElement continueButton;

    public AccountDeletedPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getAccountDeletedMessage() {
        return accountDeletedMessage.getText();
    }

    public HomePage clickContinueButton() {
        continueButton.click();
        return new HomePage(driver);
    }
}
