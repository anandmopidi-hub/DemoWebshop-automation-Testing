package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class ShippingPage {
	WebDriver driver;

    public ShippingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillShippingAddress() {

        new Select(driver.findElement(By.id("shipping-address-select")))
                .selectByVisibleText("New Address");

        new Select(driver.findElement(By.id("ShippingNewAddress_CountryId")))
                .selectByVisibleText("India");

        new Select(driver.findElement(By.id("ShippingNewAddress_StateProvinceId")))
                .selectByVisibleText("Other (Non US)");

        driver.findElement(By.id("ShippingNewAddress_Company")).sendKeys("test");
        driver.findElement(By.id("ShippingNewAddress_City")).sendKeys("Ananthapur");
        driver.findElement(By.id("ShippingNewAddress_Address1")).sendKeys("Rampuram Street");
        driver.findElement(By.id("ShippingNewAddress_ZipPostalCode")).sendKeys("515711");
        driver.findElement(By.id("ShippingNewAddress_PhoneNumber")).sendKeys("9876543210");

        driver.findElement(By.xpath("//input[@onclick='Shipping.save()']")).click();
    }

}


