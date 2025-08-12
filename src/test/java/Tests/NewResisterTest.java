package Tests;

import DriverFactory.DriverFactory;
import Pages.RegisterPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import Utilities.DataUtils;

import java.io.IOException;

import static DriverFactory.DriverFactory.quitDriver;
import static java.sql.DriverManager.getDriver;

public class NewResisterTest {
    WebDriver driver;

    @BeforeMethod
    public void Setup() throws IOException {
        driver = DriverFactory.SetupDriver();
        driver.get(DataUtils.getPropertyValue("enviroments", "Browser"));

        driver.get(DataUtils.getPropertyValue("enviroments", "Base_Url"));
    }
    @Test
    public void NewRegister(){

        new RegisterPage()
                .clickOnRegisterTab()
                .selectGender()
                .enterFirstName("Mohamed")
                .enterLastName("Adel")
                .enterEmail("mohamed@outlook.com")
                .enterCompanyName("wrox")
                .selectCheckBox()
                .enterPassword("235896474")
                .enterConfirmationPassword("235896474")
                .clickOnRegisterButton();


    }
    @AfterMethod
    public void quit(){
        quitDriver();

    }


}
