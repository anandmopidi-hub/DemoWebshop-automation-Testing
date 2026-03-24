package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
	WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void registerUser() {

        driver.findElement(By.id("gender-male")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Anand");
        driver.findElement(By.id("LastName")).sendKeys("Kumar");

        String email = "anand" + System.currentTimeMillis() + "@mail.com";
        driver.findElement(By.id("Email")).sendKeys(email);

        driver.findElement(By.id("Password")).sendKeys("Test123");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("Test123");

        driver.findElement(By.id("register-button")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();
    }

}


