package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class RegisterPage {
    private  WebDriver driver ;
    private final By registerTab = By.xpath("//a[text()='Register']");
    private final By gender = By.id("gender-male");
    private final By firstName = By.id("FirstName");
    private final By lastName = By.id("LastName");
    private final By email = By.id("Email");
    private final By companyName = By.id("Company");
    private final By newsletter = By.xpath("//*[@id=Newsletter]");
    private final By password = By.id("Password");
    private final By confirmPassword = By.id("ConfirmPassword");
    private final By registerButton = By.id("register-button");

    public RegisterPage clickOnRegisterTab() {
        Utility.clickonElement(driver,registerTab);

        return this;
    }

    public RegisterPage selectGender() {

        Utility.clickonElement(driver, gender);
        return this;
    }
    public RegisterPage enterFirstName(String firstNameText) {
        Utility.senddata(driver, firstName, firstNameText);

        return this;
    }

    public RegisterPage enterLastName(String lastNameText) {
        Utility.senddata(driver, lastName, lastNameText);

        return this;
    }

    public RegisterPage enterEmail(String emailText) {
        Utility.senddata(driver, email, emailText);

        return this;
    }

    public RegisterPage enterCompanyName(String companyNameText) {
        Utility.senddata(driver, companyName, companyNameText);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", companyName);
        return this;
    }

    public RegisterPage selectCheckBox() {
        Utility.clickonElement(driver, newsletter);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", newsletter);

        return this;
    }

    public RegisterPage enterPassword(String passwordText) {
        Utility.senddata(driver, password, passwordText);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",password);

        return this;
    }

    public RegisterPage enterConfirmationPassword(String confirmationPasswordText) {
        Utility.senddata(driver, confirmPassword,confirmationPasswordText);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", confirmPassword);

        return this;
    }

    public RegisterPage clickOnRegisterButton() {
        Utility.clickonElement(driver, registerButton);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", registerButton);
        return this;
    }


}
