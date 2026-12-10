package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SignUpPage {

    //1.CALL globals.
    
        WebDriver driver;
        WebDriverWait wait;

    //2.Constructor Mtheod.

        public SignUpPage(WebDriver driver){
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }

    //3.Page Elements.

        By registerFirstname = By.id("register-firstName");
        By registerLastName = By.id("register-lastName");
        By registerEmail = By.id("register-email");
        By registerPassword = By.id("register-password");
        By confirmPassword = By.id("register-password");
        By registerGroup = By.id("register-group");
        By registerSubmit = By.id("register-submit");


    //4.Descriptive Methods/User Actions.

    public void FillInputFields(String firstname,String lastname,String password,String email){

        System.out.println("URL: " + driver.getCurrentUrl());
        wait.until(ExpectedConditions.visibilityOfElementLocated(registerFirstname)).sendKeys(firstname);
        driver.findElement(registerLastName).sendKeys(lastname);
        driver.findElement(registerEmail).sendKeys(email);
        driver.findElement(registerPassword).sendKeys(password);
        driver.findElement(confirmPassword).sendKeys(password);
    }

    public void SelectGroup(){

        Select select = new Select(driver.findElement(registerGroup));
        select.selectByVisibleText("Do Not Use '2026'");
        
    }

    public void clickCreateAccount(){

        driver.findElement(registerSubmit).click();
    }

}
