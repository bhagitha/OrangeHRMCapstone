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

public class DashboardTest {

    WebDriver driver;
    WebDriverWait wait;


    @BeforeMethod
    public void setUp() {

      
        driver = new ChromeDriver();

    
        driver.manage().window().maximize();

      
        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

    
        driver.get(
                "https://opensource-demo.orangehrmlive.com/"
        );

        System.out.println("OrangeHRM opened");


       
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.name("username")
                )
        );

        System.out.println("Login page loaded");


       
        driver.findElement(
                By.name("username")
        ).sendKeys("Admin");


      
        driver.findElement(
                By.name("password")
        ).sendKeys("admin123");


     
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector(
                                "button[type='submit']"
                        )
                )
        ).click();

        System.out.println("Login button clicked");


        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                "//*[text()='Dashboard']"
                        )
                )
        );

        System.out.println(
                "Login successful - Dashboard loaded"
        );
    }


    @Test
    public void verifyDashboardDisplayed() {

        String heading =
                driver.findElement(
                        By.xpath(
                                "//*[text()='Dashboard']"
                        )
                ).getText();

        System.out.println(
                "Dashboard Heading: " + heading
        );

        Assert.assertEquals(
                heading,
                "Dashboard",
                "Dashboard is not displayed"
        );
    }


    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            driver.quit();

        }
    }
}