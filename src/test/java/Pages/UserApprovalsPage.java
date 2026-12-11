package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UserApprovalsPage {

    //1.Globals.

    WebDriver driver;
    WebDriverWait wait;

    //2.Constructor Method.

    public UserApprovalsPage(WebDriver driver){

        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //3.Page Elements.

    By SearchBox = By.xpath("//input[@placeholder='Search by name or email...']");
    By ApproveButton = By.xpath("//tbody//button[contains(.,'Approve')]");
    By UserCheckbox = By.xpath("//tbody//input[@type='checkbox']");


    //4.Descriptive methods/user Actions.

    public void searchUser(String email){

        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(SearchBox));
        search.clear();
        search.sendKeys(email);
    }

    public void selectUser(){
        wait.until(ExpectedConditions.elementToBeClickable(UserCheckbox)).click();
    }

    public void clickApprove(){
        wait.until(ExpectedConditions.elementToBeClickable(ApproveButton)).click();
    }

}
