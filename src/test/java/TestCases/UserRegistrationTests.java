package TestCases;

import Utils.Base;
import org.testng.annotations.Test;

import Pages.SignUpPage;

public class UserRegistrationTests extends Base {



    @Test
    public void NavigateToUserRegistration(){
        homePage.verifyLandingPage();
        homePage.clickMainLoginButton();
        //loginFormPage.clickSignUp();
    }

    @Test
    public void clickSignUpButtonTest(){
        loginFormPage.clickSignUp();
    }

    @Test 
    public void CreateAccount(){

        SignUpPage.FillInputFields();
    }

}
