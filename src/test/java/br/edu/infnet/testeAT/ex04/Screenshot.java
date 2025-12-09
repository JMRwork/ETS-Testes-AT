package br.edu.infnet.testeAT.ex04;

import java.io.File;
import java.io.IOException;
import java.util.Objects;
import java.util.function.Function;

import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestExecutionExceptionHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {

	private WebDriver driver;
	private File screenshotDir;

	public Screenshot(WebDriver driver) {
		this.driver = driver;
	}

	public void setup() {
		if (Objects.nonNull(driver)) {
			screenshotDir = new File("./Screenshots");
			if (!screenshotDir.exists()) {
				screenshotDir.mkdirs();
			}
		}
	}

	public void capture(String contextName) {
		String screenshotName = contextName + ".png";
		File screenshotFile = new File(screenshotDir, screenshotName);

		try {
			File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(scrFile, screenshotFile);
			System.out.println("Screenshot: " + screenshotFile.getAbsolutePath());
		} catch (IOException e) {
			System.err.println("Falha na captura de Imagem: " + e.getMessage());
		}
	}
}