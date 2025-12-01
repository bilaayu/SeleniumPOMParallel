package saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import saucedemo.base.BaseTest;
import saucedemo.pages.*;

public class CheckoutTest extends BaseTest {

    @Test
    public void successCheckout() {
        LoginPage login = new LoginPage(getDriver());
        ProductsPage products = new ProductsPage(getDriver());
        CartPage cart = new CartPage(getDriver());
        CheckoutInfoPage info = new CheckoutInfoPage(getDriver());
        CheckoutOverviewPage overview = new CheckoutOverviewPage(getDriver());
        CompletePage complete = new CompletePage(getDriver());

        login.open();
        login.login("standard_user", "secret_sauce");

        products.addBackpackToCart();
        products.goToCart();

        cart.clickCheckout();

        info.fillInformation("Nabila", "Ayu", "12345");
        info.clickContinue();

        overview.clickFinish();

        String header = complete.getCompleteHeader();
        Assert.assertEquals(header, "Thank you for your order!");
    }
}
