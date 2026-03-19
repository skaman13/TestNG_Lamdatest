package com.lambdatest;

import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestMuScenerio1 {

    RemoteWebDriver driver;
    WebDriverWait wait;
    SoftAssert softAssert;

    String baseUrl = "https://www.testmuai.com/selenium-playground/";

    @Parameters({"browser"})
    @BeforeMethod
    public void setUp(String browser) throws Exception {

        String username = System.getenv("LT_USERNAME");
        String accessKey = System.getenv("LT_ACCESS_KEY");

        Map<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("username", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("build", "TestMu AI Assessment");
        ltOptions.put("name", "Scenario Test");
        ltOptions.put("w3c", true);

        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("browserName", browser);
        capabilities.setCapability("browserVersion", "latest");
        capabilities.setCapability("LT:Options", ltOptions);

        driver = new RemoteWebDriver(
                new URL("https://hub.lambdatest.com/wd/hub"), capabilities);

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        softAssert = new SoftAssert();

        System.out.println("Session ID: " + driver.getSessionId());
    }

    
    @Test
    public void testScenario1() {

        // Correct navigation
        driver.get(baseUrl);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

        String expectedTitle = "TestMu AI";
        String actualTitle = driver.getTitle();

        // Expected to FAIL (as per requirement)
        softAssert.assertEquals(actualTitle, expectedTitle, "Page title mismatch!");

        softAssert.assertAll();
    }

    
    @Test
    public void testScenario2() {

    driver.get(baseUrl + "checkbox-demo");

    By checkbox = By.xpath("//input[@id='isAgeSelected']");

    wait.until(ExpectedConditions.presenceOfElementLocated(checkbox));
    wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();

    softAssert.assertTrue(driver.findElement(checkbox).isSelected());

    wait.until(ExpectedConditions.elementToBeClickable(checkbox)).click();

    softAssert.assertFalse(driver.findElement(checkbox).isSelected());

    softAssert.assertAll();
}

    
    @Test
    public void testScenario3() {

    driver.get(baseUrl + "javascript-alerts");

    By alertButton = By.xpath("//button[contains(text(),'Click Me')]");

    wait.until(ExpectedConditions.elementToBeClickable(alertButton)).click();

    Alert alert = wait.until(ExpectedConditions.alertIsPresent());

    softAssert.assertEquals(alert.getText(), "I am an alert box!");

    alert.accept();

    softAssert.assertAll();
}

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}