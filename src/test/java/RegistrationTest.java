import clients.UserApiClient;
import driver.DriverFactory;
import helpers.TestDataGenerator;
import helpers.UserAssertions;
import io.qameta.allure.Step;
import models.User;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.RegistrationPage;

import static org.junit.Assert.assertTrue;

public class RegistrationTest {

    @Rule
    public DriverFactory driverFactory = new DriverFactory();

    private WebDriver driver;
    private RegistrationPage registrationPage;
    private LoginPage loginPage;

    private final UserApiClient userApiClient = new UserApiClient();

    private User registeredUser;

    @Before
    public void setUp() {
        driver = driverFactory.getDriver();
        registrationPage = new RegistrationPage(driver);
        loginPage = new LoginPage(driver);
    }

    @After
    public void tearDown() {
        if (registeredUser != null) {
            userApiClient.delete();
        }
    }

    @Test
    public void registerFormTestWithCorrectPassword() {
        registeredUser = TestDataGenerator.uniqueUser();

        registrationPage
                .openRegisterPage()
                .setPersonalData(
                        registeredUser.getName(),
                        registeredUser.getEmail(),
                        registeredUser.getPassword()
                )
                .registerButtonClick();

        loginPage
                .setPersonalData(registeredUser.getEmail(), registeredUser.getPassword())
                .loginButtonClick();

        String accessToken = UserAssertions.assertAccessTokenNotNull(loginPage);
        userApiClient.withToken(accessToken);
    }

    @Test
    public void registerFormTestWithInvalidPassword() {
        User user = TestDataGenerator.uniqueUser();

        registrationPage
                .openRegisterPage()
                .setPersonalData(user.getName(), user.getEmail(), "12345")
                .registerButtonClick()
                .waitForErrorMessage();

        assertPasswordErrorDisplayed();
    }

    @Step("Проверяем, что отображается сообщение об ошибке пароля")
    private void assertPasswordErrorDisplayed() {
        assertTrue("Сообщение об ошибке пароля не отображается",
                registrationPage.isPasswordErrorDisplayed());
    }
}