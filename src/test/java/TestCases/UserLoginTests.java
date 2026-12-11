package TestCases;

import Utils.Base;
import Utils.DBConnection;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserLoginTests extends Base {

    @Test(priority = 1)
    public void RegisteredUserLogi(){

        homePage.clickMainLoginButton();
        loginFormPage.login(DBConnection.emailFromDB,DBConnection.passwordFromDB);

    }

    @Test(priority = 2)
    public void verifyAdminRole(){
        dashboardPage.NavigateToAdminPanel();
        Assert.assertTrue(adminPanelPage.isAdminPanelHeadingDisplayed(),"User does not have Admin role");
    }
}
