package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class T01_HardAssertLoginTest {

//Navigate to https://claruswaysda.github.io/signIn.html
//Enter username: "admin"
//Enter password: "123"
//Click Submit button
//Use hard assertions to verify:
//1-New page URL is "https://claruswaysda.github.io/signIn.html"
//2-Page contains text "Employee Table"
//3-Create class HardAssertLoginTest
//4-Use appropriate WebDriver setup and teardown
//5-Implement proper element locators
//6-Use meaningful assertion messages

    ChromeDriver driver;

    @BeforeMethod
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }


    @Test
    void test01() {
        driver.get("https://claruswaysda.github.io/signIn.html");

        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("123");
        driver.findElement(By.xpath("//input[@value='Sign In']")).click();

        String expected = "https://claruswaysda.github.io/signIn.html";
        Assert.assertEquals(driver.getCurrentUrl(), expected ,"URL doesn't match is expected URL");

        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Employee Table"), "Page doesn't contain text 'Employee Table'");

    }

    @AfterMethod
    void tearDown() throws InterruptedException {
        driver.quit();
    }
}


