import driver.DriverFactory;
import helpers.TestDataGenerator;
import io.qameta.allure.Step;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.RegistrationPage;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class RegistrationTest {

    private static final String VALID_PASSWORD = "123456";
    private static final String INVALID_PASSWORD = "12345";
    private static final String USER_NAME = "Клеопатра";
    private static final String EMAIL_PREFIX = "cleopatra";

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
    }

    @Test
    public void registerFormTestWithCorrectPassword() {
        String email = TestDataGenerator.uniqueEmail(EMAIL_PREFIX);

        registrationPage
                .openRegisterPage()
                .setPersonalData(USER_NAME, email, VALID_PASSWORD)
                .registerButtonClick();

        loginPage
                .setPersonalData(email, VALID_PASSWORD)
                .loginButtonClick();

        assertAccessTokenNotNull();
    }

    @Test
    public void registerFormTestWithInvalidPassword() {
        String email = TestDataGenerator.uniqueEmail(EMAIL_PREFIX);

        registrationPage
                .openRegisterPage()
                .setPersonalData(USER_NAME, email, INVALID_PASSWORD)
                .registerButtonClick()
                .waitForErrorMessage();

        assertPasswordErrorDisplayed();
    }

    @Step("Проверяем, что accessToken появился в localStorage")
    private void assertAccessTokenNotNull() {
        String accessToken = loginPage.getAccessTokenFromLocalStorage();
        assertNotNull("accessToken не должен быть null после успешного входа", accessToken);
    }

    @Step("Проверяем, что отображается сообщение об ошибке пароля")
    private void assertPasswordErrorDisplayed() {
        assertTrue("Сообщение об ошибке пароля не отображается",
                registrationPage.isPasswordErrorDisplayed());
    }
}