package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ShippingMethodPage {
	WebDriver driver;

    public ShippingMethodPage(WebDriver driver) {
        this.driver = driver;
    }

    public void selectShippingMethod() {

        driver.findElement(By.xpath("//input[@value='Ground___Shipping.FixedRate']")).click();
        driver.findElement(By.cssSelector("input.shipping-method-next-step-button")).click();
    }


}


