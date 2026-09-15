import driver.DriverFactory;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.RegistrationPage;

import static org.junit.Assert.assertNotNull;

public class RegistrationTest {

    @Rule
    public DriverFactory driverFactory = new DriverFactory();

    private WebDriver driver;
    private RegistrationPage registrationPage;
    private LoginPage loginPage;


    @Before
    public void setUp() {
        driver = driverFactory.getDriver();
        registrationPage = new RegistrationPage(driver);
        loginPage = new LoginPage(driver);
        registrationPage.openRegisterPage();
    }

    @Test
    public void RegisterFormTestWithCorrectPassword() {
        registrationPage.setPersonalData("Клеопатра", "AFFFFa@yandex.ru", "12345678");
        registrationPage.registerButtonClick();
        loginPage.setPersonalData("Клеопатра", "AFFFFa@yandex.ru", "12345678");
        loginPage.loginButtonClick();
        String accessToken = loginPage.getAccessTokenFromLocalStorage();
        assertNotNull("accessToken не должен быть null после успешного входа", accessToken);
    }

}
