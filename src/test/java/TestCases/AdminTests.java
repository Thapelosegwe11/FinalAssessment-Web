package TestCases;

import Pages.AdminPanelPage;
import Pages.UserManagementPage;
import Utils.Base;
import Utils.DBConnection;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLException;

public class AdminTests extends Base {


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
        userApprovalsPage.selectUser();
        userApprovalsPage.clickApprove();
    }

    @Test(priority = 4)
    public void NavigateToUsers(){
        //userApprovalsPage.selectUser();
        adminPanelPage.clickUsers();
    }

    @Test(priority = 5)
    public void MakeUserAdmin(){
        userManagementPage.searchUser(DBConnection.emailFromDB);
        userManagementPage.makeAdmin();
        userManagementPage.acceptRoleChangePopup();
    }

}

