package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddEmployeeTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

   
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

      
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.name("username")))
                .sendKeys("Admin");

        driver.findElement(By.name("password"))
                .sendKeys("admin123");

        driver.findElement(By.cssSelector("button[type='submit']"))
                .click();

     
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Dashboard']")));
    }


    @Test
    public void addEmployee() {

      
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='PIM']")))
                .click();

     
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Add Employee']")))
                .click();

       
        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h6[text()='Add Employee']")));

        Assert.assertTrue(
                heading.isDisplayed(),
                "Add Employee page is not displayed"
        );

        
        driver.findElement(
                By.cssSelector("input[placeholder='First Name']"))
                .sendKeys("Bhagitha");

     
        driver.findElement(
                By.cssSelector("input[placeholder='Middle Name']"))
                .sendKeys("T");

      
        driver.findElement(
                By.cssSelector("input[placeholder='Last Name']"))
                .sendKeys("Employee");

       
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Save']")))
                .click();

   
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Personal Details']")));

        System.out.println("Employee created successfully.");

    }
    @Test
    public void addEmployeeWithoutFirstName() {

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='PIM']")))
                .click();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Add Employee']")))
                .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[text()='Add Employee']")));

        // First Name intentionally left EMPTY

        driver.findElement(
                By.cssSelector("input[placeholder='Middle Name']"))
                .sendKeys("Test");

        driver.findElement(
                By.cssSelector("input[placeholder='Last Name']"))
                .sendKeys("Employee");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Save']")))
                .click();

        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@placeholder='First Name']/following::span[contains(@class,'oxd-input-field-error-message')][1]")
                )
        );

        Assert.assertTrue(
                errorMessage.isDisplayed(),
                "First Name validation message was not displayed"
        );

        System.out.println(
                "PASS: First Name is mandatory and validation message is displayed."
        );
    }


    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}