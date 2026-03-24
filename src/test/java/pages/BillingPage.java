package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;


public class BillingPage {
	WebDriver driver;

    public BillingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillBillingAddress() {

        driver.findElement(By.id("BillingNewAddress_Company")).sendKeys("test IT");

        new Select(driver.findElement(By.id("BillingNewAddress_CountryId")))
                .selectByVisibleText("India");

        new Select(driver.findElement(By.id("BillingNewAddress_StateProvinceId")))
                .selectByVisibleText("Other (Non US)");

        driver.findElement(By.id("BillingNewAddress_City")).sendKeys("Ananthapur");
        driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("Rampuram Street");
        driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys("515711");
        driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys("9876543210");

        driver.findElement(By.cssSelector("#billing-buttons-container input.button-1")).click();
    }


}

