package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
// Ensure you import your actual DataProvider utility class
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    // FIX: Update dataProviderClass to your custom utility class name
    @Test(dataProvider="LoginData", dataProviderClass = DataProviders.class,groups="DataDriven")
    public void verify_LoginDDT(String email, String pwd, String exp) {

        logger.info("**** Starting TC003_LoginDDT ****");
        try {
            // HomePage
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            // LoginPage
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(email);
            lp.setPassword(pwd);
            lp.clickLogin();

            // MyAccountPage
            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetPage = macc.isMyAccountPageExists();

            /* 
               Logic: 
               1. If data is Valid -> Login success (true) is Pass, Login failure (false) is Fail.
               2. If data is Invalid -> Login success (true) is Fail, Login failure (false) is Pass.
            */
         // Updated TC003_LoginDDT Logic
            

            if (exp.equalsIgnoreCase("Valid")) {
                if (targetPage == true) {
                    macc.clickLogout();
                    Assert.assertTrue(true); // Login worked as expected
                } else {
                    Assert.fail("Login failed but was expected to succeed.");
                }
            } else if (exp.equalsIgnoreCase("Invalid")) {
                if (targetPage == true) {
                    macc.clickLogout();
                    Assert.fail("Login succeeded but was expected to fail.");
                } else {
                    Assert.assertTrue(true); // Login failed as expected
                }
            }

        } catch (Exception e) {
            logger.error("Test failed due to exception: " + e.getMessage());
            Assert.fail("An unexpected exception occurred.");
        }
        
        logger.info("**** Finished TC003_LoginDDT ****");
    }
}
