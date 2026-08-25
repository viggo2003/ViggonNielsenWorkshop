package se.yrgo.selenium;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import se.yrgo.CustomConditions;

public class TodoStartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By textInput = By.cssSelector("form input[type=\"text\"]");
    private final By button = By.cssSelector("form input[value=\"Add todo\"]");
    private final By todoList = By.cssSelector(".todolist");
    private final By todoItem = By.cssSelector("li span");

    public TodoStartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public static TodoStartPage navigateTo(WebDriver driver) {
        driver.get("https://yrgo-amazing-todo-app.netlify.app");
        return new TodoStartPage(driver);
    }

    public void addTodo(String text) {
        WebElement textElem = wait.until(ExpectedConditions.presenceOfElementLocated(textInput));
        textElem.sendKeys(text);

        WebElement buttonElem = wait.until(ExpectedConditions.presenceOfElementLocated(button));
        wait.until(CustomConditions.elementHasBeenClicked(buttonElem));
    }

    public boolean hasItem(String itemText) {
        List<WebElement> items = wait.until(
            ExpectedConditions.presenceOfNestedElementsLocatedBy(todoList, todoItem)
        );
        for (WebElement elem : items) {
            if (elem.getText().equals(itemText)) {
                return true;
            }
        }
        return false;
    }
}