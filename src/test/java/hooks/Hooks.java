package hooks;

import config.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utils.WebDriverManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Hooks {
    private WebDriver driver;

    @Before
    public void setUp() {
        // Lee el browser del config.properties
        String browser = ConfigReader.get("browser");
        driver = WebDriverManager.getDriver(browser);
        driver.get(ConfigReader.get("url"));
        driver.manage().window().maximize();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (driver != null) {
            if (scenario.isFailed()) {
                TakesScreenshot ts = (TakesScreenshot) driver;
                byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "screenshot");

                // Guardar también en disco
                try {
                    File dest = new File("screenshots/" + scenario.getName() + ".png");
                    dest.getParentFile().mkdir();
                    Files.write(dest.toPath(), screenshot);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            WebDriverManager.quitDriver();
        }
    }
}
