package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UserManagementPage {

    //1.Globals.

    WebDriver driver;
    WebDriverWait wait;

    //2.Constructor Method.

    public UserManagementPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //3.Page Elements.

    By SearchUsersBox = By.xpath("//input[contains(@placeholder,'Search users')]");
    By RoleDropdown = By.xpath("//tbody//select[option[@value='admin']]");

    //4.Descriptive methods/user actions.

    public void searchUser(String email){
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(SearchUsersBox));
        search.clear();
        search.sendKeys(email);
    }

    public void makeAdmin(){
        Select role = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(RoleDropdown)));
        role.selectByValue("admin");
    }

    public void acceptRoleChangePopup(){
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }
}
