package Utils;

import Pages.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import static Utils.BrowserFactory.driver;

public class Base {

    static final BrowserFactory factory = new BrowserFactory();

    final WebDriver driver = factory.launchBrowser("chrome","https://ndosisimplifiedautomation.vercel.app/");


    public HomePage homePage = PageFactory.initElements(driver, HomePage.class);
    public LoginFormPage loginFormPage = PageFactory.initElements(driver, LoginFormPage.class);
    public SignUpPage signUpPage = PageFactory.initElements(driver, SignUpPage.class);
    public DashboardPage dashboardPage = PageFactory.initElements(driver, DashboardPage.class);
    public AdminPanelPage adminPanelPage = PageFactory.initElements(driver, AdminPanelPage.class);
    public UserApprovalsPage userApprovalsPage = PageFactory.initElements(driver, UserApprovalsPage.class);
    public UserManagementPage userManagementPage = PageFactory.initElements(driver, UserManagementPage.class);

}
