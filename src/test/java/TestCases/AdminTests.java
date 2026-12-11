package TestCases;

import Utils.Base;
import Utils.DBConnection;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLException;

public class AdminTests extends Base {

//    public static String adminEmail = "segwe.bz@gmail.com";
//    public static String adminPassword = "rA!ny@$14";



    @BeforeClass
    public void setUp()throws SQLException {
        DBConnection.getAdminDetails();
    }

    @Test(priority = 1)
    public void adminLogin(){

        homePage.verifyLandingPage();
        homePage.clickMainLoginButton();
        loginFormPage.login(DBConnection.adminEmailFromDB,DBConnection.adminPasswordFromDB);

    }

    @Test(priority = 2)
    public void NavigateToUserApprovals(){
        dashboardPage.NavigateToAdminPanel();
        adminPanelPage.clickApprovals();
    }

    @Test(priority = 3)
    public void ApproveUser(){
        userApprovalsPage.searchUser(DBConnection.emailFromDB);
    }
}

