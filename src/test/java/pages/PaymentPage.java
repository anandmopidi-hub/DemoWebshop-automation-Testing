package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PaymentPage {
	WebDriver driver;

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
    }

    public void makePayment() {

        driver.findElement(By.id("paymentmethod_2")).click();
        driver.findElement(By.cssSelector("#payment-method-buttons-container input.button-1")).click();

        new Select(driver.findElement(By.id("CreditCardType")))
                .selectByVisibleText("Master card");

        driver.findElement(By.id("CardholderName")).sendKeys("Anand Kumar");
        driver.findElement(By.id("CardNumber")).sendKeys("5555555555554444");

        new Select(driver.findElement(By.id("ExpireMonth"))).selectByVisibleText("01");
        new Select(driver.findElement(By.id("ExpireYear"))).selectByVisibleText("2026");

        driver.findElement(By.id("CardCode")).sendKeys("123");

        driver.findElement(By.cssSelector("#payment-info-buttons-container input.button-1")).click();
    }
}
