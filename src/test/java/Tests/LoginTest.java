package Tests;

import DriverFactory.DriverFactory;
import Pages.loginPage;
import Utilities.DataUtils;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.xml.dom.Tag;

import java.io.IOException;

import static DriverFactory.DriverFactory.driver;
import static DriverFactory.DriverFactory.quitDriver;

public class LoginTest {

    @BeforeMethod
    public void Setup() throws IOException {
        driver = DriverFactory.SetupDriver();
        driver.get(DataUtils.getPropertyValue("enviroments", "Browser"));

        driver.get(DataUtils.getPropertyValue("enviroments", "Base_Url"));
    }
    @Test
    public void loginpage(){

        new loginPage()
                .enterEmail("mohamed@outlook.com")
                .Password("235896474")
                .clickLoginButton();
    }
    @AfterMethod
    public void quit(){
        quitDriver();

    }
}
