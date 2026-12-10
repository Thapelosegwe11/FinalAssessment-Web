package TestCases;

import Utils.Base;
import Utils.DBConnection;
import com.github.javafaker.Faker;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.SignUpPage;

import java.sql.SQLException;

public class UserRegistrationTests extends Base {


    @BeforeClass
    public void setUp() throws SQLException {
        DBConnection.insertUserDetails(firstname,lastname,email,password);
        DBConnection.getUserDetails(email);
    }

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
        signUpPage.FillInputFields(DBConnection.firstnameFromDB,DBConnection.lastnameFromDB,DBConnection.passwordFromDB,DBConnection.emailFromDB);
        signUpPage.SelectGroup();
        signUpPage.clickCreateAccount();
    }

}
