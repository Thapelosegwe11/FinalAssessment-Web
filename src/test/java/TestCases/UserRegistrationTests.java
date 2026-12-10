package TestCases;

import Utils.Base;
import org.testng.annotations.Test;

import Pages.SignUpPage;

public class UserRegistrationTests extends Base {



    @Test
    public void CreateAccount(){
        homePage.verifyLandingPage();
        homePage.clickMainLoginButton();
        signUpPage.FillInputFields("Thapelo","Segwe","password","T@example.com)");
        signUpPage.SelectGroup();
        signUpPage.clickCreateAccount();
    }

}
