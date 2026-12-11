package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminPanelPage {


        //1.Globals.
        WebDriver driver;
        WebDriverWait wait;

        //2.Constructor.
        public AdminPanelPage(WebDriver driver){
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

        //3.Page elements.
        By ApprovalsButton = By.xpath("//button[contains(.,'Approvals')]");
        By UsersButton = By.xpath("//button[contains(.,'Users')]");
        By AdminPanelHeading = By.xpath("//h2[contains(.,'Admin Panel')]");

        //4.Descriptive methods/user actions.

        public void clickApprovals(){

            wait.until(ExpectedConditions.elementToBeClickable(ApprovalsButton)).click();
        }

        public void clickUsers(){
            wait.until(ExpectedConditions.elementToBeClickable(UsersButton)).click();
        }

        public boolean isAdminPanelHeadingDisplayed(){

            return wait.until(ExpectedConditions.visibilityOfElementLocated(AdminPanelHeading)).isDisplayed();
        }


    }

