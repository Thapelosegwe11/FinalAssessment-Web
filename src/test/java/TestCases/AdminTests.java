package TestCases;

import Utils.Base;
import org.testng.annotations.Test;

public class AdminTests extends Base {

    public static String adminEmail = "segwe.bz@gmail.com";
    public static String adminPassword = "rA!ny@$14";


    @Test(priority = 1)
    public void adminLogin(){

        homePage.verifyLandingPage();
        homePage.clickMainLoginButton();
        loginFormPage.login(adminEmail, adminPassword);

    }

    @Test(priority = 2)
    public void NavigateToUserApprovals(){
        dashboardPage.NavigateToAdminPanel();
        adminPanelPage.clickApprovals();
    }
}

