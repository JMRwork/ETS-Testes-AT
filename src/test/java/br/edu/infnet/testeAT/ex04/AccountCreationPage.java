package br.edu.infnet.testeAT.ex04;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AccountCreationPage {
	 private WebDriver driver;

	    @FindBy(id = "id_gender1")
	    private WebElement titleMr;

	    @FindBy(id = "id_gender2")
	    private WebElement titleMrs;

	    @FindBy(id = "password")
	    private WebElement passwordInput;

	    @FindBy(id = "days")
	    private WebElement daysDropdown;

	    @FindBy(id = "months")
	    private WebElement monthsDropdown;

	    @FindBy(id = "years")
	    private WebElement yearsDropdown;

	    @FindBy(id = "newsletter")
	    private WebElement newsletterCheckbox;

	    @FindBy(id = "optin")
	    private WebElement specialOffersCheckbox;

	    @FindBy(id = "first_name")
	    private WebElement firstNameInput;

	    @FindBy(id = "last_name")
	    private WebElement lastNameInput;

	    @FindBy(id = "company")
	    private WebElement companyInput;

	    @FindBy(id = "address1")
	    private WebElement address1Input;

	    @FindBy(id = "address2")
	    private WebElement address2Input;

	    @FindBy(id = "country")
	    private WebElement countryDropdown;

	    @FindBy(id = "state")
	    private WebElement stateInput;

	    @FindBy(id = "city")
	    private WebElement cityInput;

	    @FindBy(id = "zipcode")
	    private WebElement zipcodeInput;

	    @FindBy(id = "mobile_number")
	    private WebElement mobileNumberInput;

	    @FindBy(xpath = "//button[@data-qa='create-account']")
	    private WebElement createAccountButton;

	    public AccountCreationPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }

	    public AccountCreationPage selectTitleMr() {
	        titleMr.click();
	        return this;
	    }

	    public AccountCreationPage selectTitleMrs() {
	        titleMrs.click();
	        return this;
	    }

	    public AccountCreationPage setPassword(String password) {
	        passwordInput.sendKeys(password);
	        return this;
	    }

	    public AccountCreationPage setDateOfBirth(String day, String month, String year) {
	        Select daySelect = new Select(daysDropdown);
	        daySelect.selectByValue(day);

	        Select monthSelect = new Select(monthsDropdown);
	        monthSelect.selectByValue(month);

	        Select yearSelect = new Select(yearsDropdown);
	        yearSelect.selectByValue(year);
	        
	        return this;
	    }

	    public AccountCreationPage setFirstName(String firstName) {
	        firstNameInput.sendKeys(firstName);
	        return this;
	    }

	    public AccountCreationPage setLastName(String lastName) {
	        lastNameInput.sendKeys(lastName);
	        return this;
	    }

	    public AccountCreationPage setCompany(String company) {
	        companyInput.sendKeys(company);
	        return this;
	    }

	    public AccountCreationPage setAddress1(String address1) {
	        address1Input.sendKeys(address1);
	        return this;
	    }

	    public AccountCreationPage setAddress2(String address2) {
	        address2Input.sendKeys(address2);
	        return this;
	    }

	    public AccountCreationPage setCountry(String country) {
	        Select countrySelect = new Select(countryDropdown);
	        countrySelect.selectByVisibleText(country);
	        return this;
	    }

	    public AccountCreationPage setState(String state) {
	        stateInput.sendKeys(state);
	        return this;
	    }

	    public AccountCreationPage setCity(String city) {
	        cityInput.sendKeys(city);
	        return this;
	    }

	    public AccountCreationPage setZipcode(String zipcode) {
	        zipcodeInput.sendKeys(zipcode);
	        return this;
	    }

	    public AccountCreationPage setMobileNumber(String mobileNumber) {
	        mobileNumberInput.sendKeys(mobileNumber);
	        return this;
	    }

	    public AccountCreatedPage clickCreateAccountButton() {
	        createAccountButton.click();
	        return new AccountCreatedPage(driver);
	    }

}
