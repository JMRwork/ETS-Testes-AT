package br.edu.infnet.testeAT.ex04;

import static org.junit.Assert.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomationExerciseTest {
	String URL = "https://automationexercise.com/";
	WebDriver driver;
	Screenshot screenshot;

	@BeforeEach
	public void setUp() {
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		//options.setBinary("C:\\Program Files\\Google\\Chrome Dev\\Application\\chrome.exe");
		options.addArguments("--incognito");
		options.addArguments("--start-maximized");
		driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		screenshot = new Screenshot(driver);
		driver.get("https://automationexercise.com");
	}

	@AfterEach
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

	@Test
	public void credenciaisInvalidasAoLogar() {
		SignupLoginPage loginPage = new HomePage(driver).clickSignupLogin().setLoginEmail("valido_e_nao_loga@email.com")
				.setLoginPassword("senhavalida").clickLoginButton();
		boolean loginInvalido = loginPage.getLoginErrorMessage().contains("incorrect");
		if (!loginInvalido) {
			screenshot.capture("credenciais_invalidas_ao_logar_fail");
		}
		assertTrue(loginInvalido);
	}

	@Test
	public void registrarComSucessoEDeletaConta() {
		AccountCreatedPage signupCompleto = new HomePage(driver).clickSignupLogin()
				.signup("Cliente", "cliente@email.com").selectTitleMr().setPassword("senha123")
				.setDateOfBirth("10", "10", "1990").setFirstName("Cliente").setLastName("Fulano")
				.setAddress1("Cidade, Rua A").setCompany("Infnet").setCountry("India").setCity("São Paulo")
				.setState("São Paulo").setZipcode("10101010").setMobileNumber("555-5555-5555")
				.clickCreateAccountButton();

		if (!signupCompleto.getAccountCreatedMessage().contains("CREATED")) {
			screenshot.capture("signup_completo_fail");
		}
		assertTrue(signupCompleto.getAccountCreatedMessage().contains("CREATED"));

		AccountDeletedPage deletouConta = signupCompleto.clickContinueButton().clickDeleteAccount();
		if (!deletouConta.getAccountDeletedMessage().contains("DELETED")) {
			screenshot.capture("deletou_conta_completo_fail");
		}
		assertTrue(deletouConta.getAccountDeletedMessage().contains("DELETED"));

		HomePage home = deletouConta.clickContinueButton();
		assertTrue(home.getSignupLoginEnabled());
	}
	
	@Test
	void loginComCredencialValidaEDesloga() {
		SignupLoginPage signupELoginCompleto = new HomePage(driver).clickSignupLogin()
				.signup("Cliente", "teste_valido2@email.com").selectTitleMr().setPassword("senha123")
				.setDateOfBirth("10", "10", "1990").setFirstName("Cliente").setLastName("Fulano")
				.setAddress1("Cidade, Rua A").setCompany("Infnet").setCountry("India").setCity("São Paulo")
				.setState("São Paulo").setZipcode("10101010").setMobileNumber("555-5555-5555")
				.clickCreateAccountButton().clickContinueButton().clickLogout().clickSignupLogin()
				.setLoginEmail("teste_valido2@email.com")
				.setLoginPassword("senha123")
				.clickLoginButton();
		
		assertTrue(new HomePage(driver).isLoggedIn());
		new HomePage(driver).clickDeleteAccount().clickContinueButton();
	}
}
