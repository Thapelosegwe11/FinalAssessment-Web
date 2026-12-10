package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {

    //1.Globals.

    WebDriver driver;
    WebDriverWait wait;


    //2.Constructor.

    public DashboardPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //3.Page Elements.

    By MenuButton = By.xpath("//span[text(),'Menu']");
    By AdminPanelButton = By.xpath("//div[contains(class, 'nav-dropdown')]//span[text(),'Admin Panel']");


    //4.Descriptive methods.

    public void NavigateToAdminPanel(){
        wait.until(ExpectedConditions.elementToBeClickable(MenuButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(AdminPanelButton)).click();
    }
}
