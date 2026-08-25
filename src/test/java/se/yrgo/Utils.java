package se.yrgo;

import java.time.*;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import se.yrgo.pos.*;

@Disabled
public final class Utils {
    private Utils() {
    }

    public static StartPage openStartPage(WebDriver driver) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://laromedel.nu/selenium");
        return new StartPage(driver);
    }

    public static WebElement find(WebDriver driver, By locator) {
        final var wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        return driver.findElement(locator);
    }

    public static Select findSelect(WebDriver driver, By locator) {
        return new Select(find(driver, locator));
    }
}
