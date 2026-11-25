package Baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Libararyclass {

    public static WebDriver driver;          // static: shared by all step classes

    @Before
    public void launchapp() {
        driver = new ChromeDriver();         // no WebDriverManager needed
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After
    public void closeapp() {
        if (driver != null) {
            driver.quit();                   // quit() closes all windows and ends the session
            driver = null;
        }
    }
}