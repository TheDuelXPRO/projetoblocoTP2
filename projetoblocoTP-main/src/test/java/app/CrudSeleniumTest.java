package app;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.Main;
import pages.FormPage;
import pages.ListPage;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CrudSeleniumTest {

    private static WebDriver driver;
    private static final String BASE_URL = "http://localhost:4567";

    @BeforeAll
    public static void beforeAll() {
        try {
            Main.main(new String[]{});
        } catch (Exception ignored) { }
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
        driver.manage().window().maximize();
    }

    @AfterAll
    public static void afterAll() {
        if (driver != null) driver.quit();
    }

    @Test
    @Order(1)
    public void fluxoCompletoCriarEditarExcluir() {
        ListPage list = new ListPage(driver, BASE_URL).open();
        list.clickNew();

        FormPage form = new FormPage(driver, BASE_URL);
        Assertions.assertTrue(form.isLoaded());

        String email = "user" + System.currentTimeMillis() + "@mail.com";
        form.fill("Usuário Teste", email);
        form.save();

        list = new ListPage(driver, BASE_URL);
        Assertions.assertTrue(list.hasRowWithEmail(email));

        list.clickEditByEmail(email);
        form = new FormPage(driver, BASE_URL);
        String email2 = "user-edit" + System.currentTimeMillis() + "@mail.com";
        form.fill("Usuário Editado", email2);
        form.save();

        list = new ListPage(driver, BASE_URL);
        Assertions.assertTrue(list.hasRowWithEmail(email2));

        list.clickDeleteByEmail(email2);
        Assertions.assertFalse(list.hasRowWithEmail(email2));
    }

    @ParameterizedTest
    @CsvSource({
            "Maria da Silva, maria.param@mail.com",
            "Joao Souza, joao.param@mail.com"
    })
    @Order(2)
    public void criacaoParametrizada(String nome, String email) {
        ListPage list = new ListPage(driver, BASE_URL).open();
        list.clickNew();
        FormPage form = new FormPage(driver, BASE_URL);
        form.fill(nome, email);
        form.save();
        list = new ListPage(driver, BASE_URL);
        Assertions.assertTrue(list.hasRowWithEmail(email));
    }
}
