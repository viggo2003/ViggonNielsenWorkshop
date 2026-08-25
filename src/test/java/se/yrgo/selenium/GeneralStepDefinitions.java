package se.yrgo.selenium;

import java.time.Duration;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GeneralStepDefinitions {

    // Public static variable so other step definition classes can access the exact same browser instance
    public static WebDriver driver;
    private TodoStartPage startPage;

    @Before("@Selenium")
    public void setupDriver() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @After("@Selenium")
    public void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("the user is on the start page.")
    public void the_user_is_on_the_start_page() {
        startPage = TodoStartPage.navigateTo(driver);
    }
}