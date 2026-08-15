package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginNegativeTest {

    WebDriver driver;
    WebDriverWait wait;

    String url = "https://opensource-demo.orangehrmlive.com/";

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
              .implicitlyWait(Duration.ofSeconds(5));

        wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        driver.get(url);
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }

    // ------------------------------------------------
    // TC_LOGIN_001
    // Valid UserName + Valid Password
    // ------------------------------------------------

    @Test
    public void validLoginTest() {

        driver.findElement(By.name("username"))
              .sendKeys("Admin");

        driver.findElement(By.name("password"))
              .sendKeys("admin123");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        String dashboardText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("h6")
                )
        ).getText();

        System.out.println(
                "Page heading: " + dashboardText
        );

        Assert.assertEquals(
                dashboardText,
                "Dashboard",
                "Dashboard was not displayed after valid login"
        );
    }


    // ------------------------------------------------
    // TC_LOGIN_002
    // Invalid Username + Valid Password
    // ------------------------------------------------

    @Test
    public void invalidUsernameTest() {

        driver.findElement(By.name("username"))
              .sendKeys("invalid");

        driver.findElement(By.name("password"))
              .sendKeys("admin123");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        String errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-alert-content-text")
                )
        ).getText();

        System.out.println(
                "Error Message: " + errorMessage
        );

        Assert.assertTrue(
                errorMessage.length() > 0,
                "Error message was not displayed"
        );
    }


    // ------------------------------------------------
    // TC_LOGIN_003
    // Valid Username + Invalid Password
    // ------------------------------------------------

    @Test
    public void invalidPasswordTest() {

        driver.findElement(By.name("username"))
              .sendKeys("Admin");

        driver.findElement(By.name("password"))
              .sendKeys("WrongPassword123");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        String errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-alert-content-text")
                )
        ).getText();

        System.out.println(
                "Error Message: " + errorMessage
        );

        Assert.assertTrue(
                errorMessage.length() > 0,
                "Error message was not displayed"
        );
    }


    // ------------------------------------------------
    // TC_LOGIN_004
    // Invalid Username + Invalid Password
    // ------------------------------------------------

    @Test
    public void invalidUsernameAndPasswordTest() {

        driver.findElement(By.name("username"))
              .sendKeys("WrongUser");

        driver.findElement(By.name("password"))
              .sendKeys("WrongPassword123");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        String errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-alert-content-text")
                )
        ).getText();

        System.out.println(
                "Error Message: " + errorMessage
        );

        Assert.assertTrue(
                errorMessage.length() > 0,
                "Error message was not displayed"
        );
    }


    // ------------------------------------------------
    // TC_LOGIN_005
    // Blank Username
    // ------------------------------------------------

    @Test
    public void blankUsernameTest() {

        driver.findElement(By.name("password"))
              .sendKeys("admin123");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        String errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-input-group__message")
                )
        ).getText();

        System.out.println(
                "Validation Message: " + errorMessage
        );

        Assert.assertTrue(
                errorMessage.length() > 0,
                "Username validation message was not displayed"
        );
    }


    // ------------------------------------------------
    // TC_LOGIN_006
    // Blank Password
    // ------------------------------------------------

    @Test
    public void blankPasswordTest() {

        driver.findElement(By.name("username"))
              .sendKeys("Admin");

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        String errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".oxd-input-group__message")
                )
        ).getText();

        System.out.println(
                "Validation Message: " + errorMessage
        );

        Assert.assertTrue(
                errorMessage.length() > 0,
                "Password validation message was not displayed"
        );
    }


    // ------------------------------------------------
    // TC_LOGIN_007
    // Both Fields Blank
    // ------------------------------------------------

    @Test
    public void blankUsernameAndPasswordTest() {

        driver.findElement(
                By.cssSelector("button[type='submit']")
        ).click();

        int validationMessages =
                driver.findElements(
                        By.cssSelector(".oxd-input-group__message")
                ).size();

        System.out.println(
                "Validation messages: "
                + validationMessages
        );

        Assert.assertEquals(
                validationMessages,
                2,
                "Both mandatory field validations were not displayed"
        );
    }


    // ------------------------------------------------
    // TC_LOGIN_008
    // Password Masking
    // ------------------------------------------------

    @Test
    public void passwordMaskingTest() {

        String passwordFieldType =
                driver.findElement(
                        By.name("password")
                ).getAttribute("type");

        System.out.println(
                "Password field type: "
                + passwordFieldType
        );

        Assert.assertEquals(
                passwordFieldType,
                "password",
                "Password is not masked"
        );
    }


    // ------------------------------------------------
    // TC_LOGIN_009
    // Five Failed Login Attempts
    // ------------------------------------------------

    @Test
    public void fiveFailedLoginAttemptsTest() {

        for (int attempt = 1; attempt <= 5; attempt++) {

            driver.findElement(By.name("username"))
                  .clear();

            driver.findElement(By.name("username"))
                  .sendKeys("Admin");

            driver.findElement(By.name("password"))
                  .clear();

            driver.findElement(By.name("password"))
                  .sendKeys("WrongPassword123");

            driver.findElement(
                    By.cssSelector("button[type='submit']")
            ).click();

            System.out.println(
                    "Completed failed login attempt: "
                    + attempt
            );

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector(".oxd-alert-content-text")
                    )
            );
        }

        String finalMessage =
                driver.findElement(
                        By.cssSelector(".oxd-alert-content-text")
                ).getText();

        System.out.println(
                "Message after fifth attempt: "
                + finalMessage
        );


    }

    
}