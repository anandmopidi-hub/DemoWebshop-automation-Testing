package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ConfirmOrderPage {
	WebDriver driver;

    public ConfirmOrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void confirmOrder() {

        driver.findElement(By.cssSelector("#confirm-order-buttons-container input.button-1")).click();
        driver.findElement(By.cssSelector(".order-completed-continue-button")).click();
    }

}
