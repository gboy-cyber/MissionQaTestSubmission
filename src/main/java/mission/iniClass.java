package mission;

import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.OverviewPage;
import pages.ProductPage;
import pages.SamplePage;

public class iniClass {
    public static SamplePage samplePage;
    public static LoginPage loginPage;
    public static CartPage cartPage;
    public static CheckoutPage checkoutPage;
    public static ProductPage productPage ;
    public static OverviewPage overviewPage;


    public iniClass() {
        samplePage = new SamplePage();
        loginPage= new LoginPage();
        cartPage= new CartPage();
        checkoutPage= new CheckoutPage();
        productPage = new ProductPage();
        overviewPage= new OverviewPage();
    }
}
