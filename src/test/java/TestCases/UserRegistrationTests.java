package TestCases;

import Utils.Base;
import com.github.javafaker.Faker;
import org.testng.annotations.Test;

import Pages.SignUpPage;

public class UserRegistrationTests extends Base {

    Faker faker = new Faker();

    String firstname = faker.name().firstName();
    String lastname = faker.name().lastName();
    String email = "TheGoat" + faker.internet().emailAddress();
    String password = "Test@" + faker.internet().password();



    @Test
    public void CreateAccount(){
        homePage.verifyLandingPage();
        homePage.clickMainLoginButton();
        loginFormPage.clickSignUp();
        signUpPage.FillInputFields(firstname,lastname,password,email);
        signUpPage.SelectGroup();
        signUpPage.clickCreateAccount();
    }

}
