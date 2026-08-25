package se.yrgo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

@Disabled
public class BasicFunctionsTest {
    WebDriver driver;

    @BeforeEach
    void setupTest() {
        driver = new ChromeDriver();
    }

    @AfterEach
    void teardown() {
        driver.quit();
    }

    @Test
    void goToAndVerifyPage() {
        driver.get("https://yrgo-amazing-todo-app.netlify.app/");
        String title = driver.getTitle();
        assertNotNull(title);
        assertEquals(title, "Todo App");
    }

    @Test
    void showOnlyNotDone() {
        driver.get("https://yrgo-amazing-todo-app.netlify.app/done");

        WebElement parent = driver.findElement(By.className("todolist"));

        List<WebElement> children = parent.findElements(By.xpath("./child::*"));

        assertEquals(children, new ArrayList<>());

        var data = "[{\"name\":\"Item 4\",\"done\":false}]";
        ((JavascriptExecutor) driver).executeScript("localStorage.setItem('todolist', '" +
                data + "')");

    }

    @Test
    void showOnlyDoneAtDonePgae() {
        var data = "[{\"name\":\"Item 4\",\"done\":false}]";
        ((JavascriptExecutor) driver).executeScript("localStorage.setItem('todolist', '" +
                data + "')");

    }
}
