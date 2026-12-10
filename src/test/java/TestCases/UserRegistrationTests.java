package TestCases;

import Utils.Base;
import org.testng.annotations.Test;

import Pages.SignUpPage;

public class UserRegistrationTests extends Base {



    @Test
    public void CreateAccount(){
        homePage.verifyLandingPage();
        homePage.clickMainLoginButton();
        loginFormPage.clickSignUp();
        signUpPage.FillInputFields("Thapelo","Segwe","p@ssword","Thapelo.test@gmail.com");
        signUpPage.SelectGroup();
        signUpPage.clickCreateAccount();
    }

}
