package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormPage extends BasePage {

    public FormPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public boolean isLoaded() {
        return driver.findElements(By.id("form-container")).size() > 0;
    }

    public void fill(String nome, String email) {
        driver.findElement(By.id("nome")).clear();
        driver.findElement(By.id("nome")).sendKeys(nome);
        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("email")).sendKeys(email);
    }

    public void save() {
        driver.findElement(By.id("salvar")).click();
    }

    public void back() {
        driver.findElement(By.id("voltar")).click();
    }

    public String getErrorAlertTextOrNull() {
        var els = driver.findElements(By.cssSelector(".alert.alert-danger"));
        if (els.isEmpty()) return null;
        return els.get(0).getText().trim();
    }
}
