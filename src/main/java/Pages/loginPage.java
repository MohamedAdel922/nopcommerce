package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {
    private WebDriver driver ;
    private final By clickOnloginTab = By.xpath("//a[text()='Log in']");
    private final By Email = By.id("Email");
    private final By Password = By.id("Password");
    private final By loginButton = By.xpath("//button[text()='Log in']");
    public loginPage clickOnLoginTab(){

        Utility.clickonElement(driver,clickOnloginTab);
        return this;
    }
    public loginPage enterEmail(String email){

        Utility.clickonElement(driver,Email);
        return this;
    }
    public loginPage Password(String password){

        Utility.clickonElement(driver, Password);
        return this;
    }
    public loginPage clickLoginButton(){

        Utility.clickonElement(driver,loginButton);
        return this;
    }



}
