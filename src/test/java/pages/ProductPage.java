package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
	WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectProduct() {

        driver.findElement(By.linkText("Books")).click();
        driver.findElement(By.linkText("Fiction")).click();
        driver.findElement(By.id("add-to-cart-button-45")).click();
    }
}

