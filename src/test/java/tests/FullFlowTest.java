package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import base.BaseTest;
import pages.BillingPage;
import pages.CartPage;
import pages.ConfirmOrderPage;
import pages.HomePage;
import pages.PaymentPage;
import pages.ProductPage;
import pages.RegisterPage;
import pages.ShippingMethodPage;
import pages.ShippingPage;

public class FullFlowTest extends BaseTest {

    HomePage home;
    RegisterPage register;
    ProductPage product;
    CartPage cart;
    BillingPage billing;
    ShippingPage shipping;
    ShippingMethodPage shippingMethod;
    PaymentPage payment;
    ConfirmOrderPage confirm;

    ExtentTest test;

    @Test
    public void TC01_registerUser() {

        test = extent.createTest("TC01 Register User");

        home = new HomePage(driver);
        register = new RegisterPage(driver);

        home.clickRegister();
        register.registerUser();

        test.pass("User Registered Successfully");
    }

    @Test(dependsOnMethods = "TC01_registerUser")
    public void TC02_selectProduct() {

        test = extent.createTest("TC02 Select Product");

        product = new ProductPage(driver);
        product.selectProduct();

        test.pass("Product Selected");
    }

    @Test(dependsOnMethods = "TC02_selectProduct")
    public void TC03_goToCart() {

        test = extent.createTest("TC03 Go To Cart");

        cart = new CartPage(driver);
        cart.goToCartAndCheckout();

        test.pass("Product Added To Cart");
    }

    @Test(dependsOnMethods = "TC03_goToCart")
    public void TC04_fillBilling() {

        test = extent.createTest("TC04 Fill Billing Address");

        billing = new BillingPage(driver);
        billing.fillBillingAddress();

        test.pass("Billing Address Entered");
    }

    @Test(dependsOnMethods = "TC04_fillBilling")
    public void TC05_fillShipping() {

        test = extent.createTest("TC05 Fill Shipping Address");

        shipping = new ShippingPage(driver);
        shipping.fillShippingAddress();

        test.pass("Shipping Address Entered");
    }

    @Test(dependsOnMethods = "TC05_fillShipping")
    public void TC06_selectShippingMethod() {

        test = extent.createTest("TC06 Select Shipping Method");

        shippingMethod = new ShippingMethodPage(driver);
        shippingMethod.selectShippingMethod();

        test.pass("Shipping Method Selected");
    }

    @Test(dependsOnMethods = "TC06_selectShippingMethod")
    public void TC07_makePayment() {

        test = extent.createTest("TC07 Make Payment");

        payment = new PaymentPage(driver);
        payment.makePayment();

        test.pass("Payment Completed");
    }

    @Test(dependsOnMethods = "TC07_makePayment")
    public void TC08_confirmOrder() {

        test = extent.createTest("TC08 Confirm Order");

        confirm = new ConfirmOrderPage(driver);
        confirm.confirmOrder();

        test.pass("Order Confirmed");
    }

    @Test(dependsOnMethods = "TC08_confirmOrder")
    public void TC09_verifySuccess() {

        test = extent.createTest("TC09 Verify Success");

        System.out.println("FULL FRAMEWORK FLOW PASSED");

        test.pass("Full Flow Completed Successfully");

        driver.quit();
    }
}
