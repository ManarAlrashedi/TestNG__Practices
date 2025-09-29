package tests;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utilities.TestBase;

public class T202 extends TestBase {

    /* Task 3: Negative Testing with Data Provider
       Go to https://claruswaysda.github.io/signln.html
       Do negative test with all scenarios
    */

    @Test(dataProvider = "negativeLoginData")
    void negativeLoginTest(String username, String password) {
        driver.get("https://practicetestautomation.com/practice-test-login/");
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("submit")).click();
    }


    @DataProvider
    public Object[][] negativeLoginData() {
        return new Object[][]{
                // username and password incorrect
                {"User", "67864"},
                // Correct username, incorrect password
                {"student", "12345"},
                // Incorrect username, correct password
                {"student56", "Password123"},
                // Empty username, correct password
                {"", "Password123"},
                // Correct username, empty password
                {"student", ""},
                // Both username and password empty
                {"", ""},
                // Correct username and password
                {"student", "Password123"}
        };
    }















}
