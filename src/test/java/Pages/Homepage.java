package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class Homepage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public static final String URL =
        "https://jstestingacademy.co.in/qa-apps/shopkart/index.html";


    By heroHeading   = By.tagName("h1");
    
    By homeLink      = By.linkText("Home");
    
    By myOrdersLink  = By.linkText("My Orders");
    
    By loginLink     = By.linkText("Login");
    
    By cartLink      = By.partialLinkText("Cart");
    
    By shopElectronics = By.linkText("Shop electronics");

    By searchBox     = By.cssSelector("input[type='search'], #search");
    
    By sortDropdown  = By.cssSelector("select");
    
    By productCards  = By.cssSelector("[data-testid*='product']");

    public Homepage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(URL);
    }

    public String getHeadingText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(heroHeading)).getText();
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public boolean isNavLinkDisplayed(String linkText) {
        return driver.findElement(By.linkText(linkText)).isDisplayed();
    }

    public void clickNavLink(String linkText) {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(linkText))).click();
    }

    public void search(String text) {
        WebElement box = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        box.clear();
        box.sendKeys(text, Keys.ENTER);
    }

    public void sortBy(String visibleText) {
        new Select(driver.findElement(sortDropdown)).selectByVisibleText(visibleText);
    }

    public void clickShopElectronics() {
        wait.until(ExpectedConditions.elementToBeClickable(shopElectronics)).click();
    }

    public int getProductCount() {
        return driver.findElements(productCards).size();
    }
}