import driver.DriverFactory;
import helpers.UserAssertions;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import models.User;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;
import pages.MainPage;
import pages.RegistrationPage;
import pages.ResetPasswordPage;
import rules.UserCleanupRule;

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Consumer;

@Epic("Stellar Burgers UI")
@Feature("Вход в аккаунт")
@RunWith(Parameterized.class)
public class LoginTest {

    @Rule
    public DriverFactory driverFactory = new DriverFactory();

    @Rule
    public UserCleanupRule userCleanupRule = new UserCleanupRule();

    private WebDriver driver;
    private LoginPage loginPage;

    private final String scenarioName;
    private final Consumer<LoginTest> scenario;

    public LoginTest(String scenarioName, Consumer<LoginTest> scenario) {
        this.scenarioName = scenarioName;
        this.scenario = scenario;
    }

    @Parameterized.Parameters(name = "{0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"Переход со страницы регистрации", (Consumer<LoginTest>) t ->
                        new RegistrationPage(t.driver)
                                .openRegisterPage()
                                .goToLoginButtonClick()
                },
                {"Переход с главной через кнопку Войти", (Consumer<LoginTest>) t ->
                        new MainPage(t.driver)
                                .openMainPage()
                                .loginButtonClick()
                },
                {"Переход с главной через Личный кабинет", (Consumer<LoginTest>) t ->
                        new MainPage(t.driver)
                                .openMainPage()
                                .personalAccountButtonClick()
                },
                {"Переход со страницы восстановления пароля", (Consumer<LoginTest>) t ->
                        new ResetPasswordPage(t.driver)
                                .openResetPasswordPage()
                                .loginButtonClick()
                }
        });
    }

    @Before
    public void setUp() {
        driver = driverFactory.getDriver();
        loginPage = new LoginPage(driver);
    }

    @DisplayName("Проверка возможности входа в аккаунт")
    @Description("Вход в аккаунт возможен из разных мест в приложении - получаем токен пользователя после успешного логина")
    @Test
    public void shouldOpenLoginPage() {
        scenario.accept(this);
        userCleanupRule.createViaApi();
        User user = userCleanupRule.getUser();

        loginPage
                .openLoginPage()
                .setPersonalData(user.getEmail(), user.getPassword())
                .loginButtonClick();

        UserAssertions.assertAccessTokenNotNull(loginPage);
    }
}