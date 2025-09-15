package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.RegistrationPage;

import java.io.IOException;

public class RegistrationTests extends BaseTest {
    private final String baseUrl = "https://viaxco-ecommerce-demo.netlify.app/";

    @DataProvider(name = "registrationData")
    public Object[][] registrationData() {
        return new Object[][] {


                {"sampathdh12gmail.com", "971191023V"} // change expected
        };


        }


    @Test(dataProvider = "registrationData")
    public void User_register_with_invalid_email_valid_password(String email,String password) throws IOException {
        RegistrationPage registrationPage = setup();
        registrationPage.open(baseUrl);
        registrationPage.clickSignInBtn();
        registrationPage.clickSignUpBtn();
        registrationPage.enterEmail(email);
        registrationPage.enterPassword(password);
        registrationPage.clickRegister();

        String emailErrorMessage =  registrationPage.getErrorMessage();
        Assert.assertEquals(emailErrorMessage,"valid email required");

    }


    }

