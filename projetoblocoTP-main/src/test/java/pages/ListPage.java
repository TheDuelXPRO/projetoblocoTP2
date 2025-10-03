package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ListPage extends BasePage {

    public ListPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public ListPage open() {
        driver.get(baseUrl + "/clientes");
        return this;
    }

    public boolean hasRowWithEmail(String email) {
        return driver.findElements(By.xpath("//table//tr/td[2][normalize-space()='" + email + "']")).size() > 0;
    }

    public void clickNew() {
        driver.findElement(By.linkText("Novo")).click();
    }

    public void clickEditByEmail(String email) {
        WebElement row = driver.findElement(By.xpath("//table//tr[td[2][normalize-space()='"+email+"']]"));
        row.findElement(By.linkText("Editar")).click();
    }

    public void clickDeleteByEmail(String email) {
        WebElement row = driver.findElement(By.xpath("//table//tr[td[2][normalize-space()='"+email+"']]"));
        row.findElement(By.cssSelector("form[action*='/excluir'] button")).click();
        driver.switchTo().alert().accept();
    }
}
