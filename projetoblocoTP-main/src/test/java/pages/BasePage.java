package pages;

import org.openqa.selenium.WebDriver;

public class BasePage {
    protected final WebDriver driver;
    protected final String baseUrl;

    public BasePage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
    }
}
