package Utils;

import Pages.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class Base {

    static final BrowserFactory factory = new BrowserFactory();

    public WebDriver driver;

    public HomePage homePage;
    public LoginFormPage loginFormPage;
    public SignUpPage signUpPage;
    public DashboardPage dashboardPage;
    public AdminPanelPage adminPanelPage;
    public UserApprovalsPage userApprovalsPage;
    public UserManagementPage userManagementPage;

    @BeforeClass
    public void startBrowser(){
        driver = factory.launchBrowser("chrome","https://ndosisimplifiedautomation.vercel.app/");

        homePage = PageFactory.initElements(driver, HomePage.class);
        loginFormPage = PageFactory.initElements(driver, LoginFormPage.class);
        signUpPage = PageFactory.initElements(driver, SignUpPage.class);
        dashboardPage = PageFactory.initElements(driver, DashboardPage.class);
        adminPanelPage = PageFactory.initElements(driver, AdminPanelPage.class);
        userApprovalsPage = PageFactory.initElements(driver, UserApprovalsPage.class);
        userManagementPage = PageFactory.initElements(driver, UserManagementPage.class);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown(){
        if (driver != null) {
            driver.quit();
        }
    }
}