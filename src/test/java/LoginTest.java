import driver.DriverFactory;
import io.qameta.allure.Step;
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

import java.util.Arrays;
import java.util.Collection;
import java.util.function.Consumer;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class LoginTest {

    @Rule
    public DriverFactory driverFactory = new DriverFactory();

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
                {"Переход со страницы регистрации", (Consumer<LoginTest>) t -> {
                    RegistrationPage page = new RegistrationPage(t.driver);
                    page.openRegisterPage();
                    page.goToLoginButtonClick();
                }},
                {"Переход с главной через кнопку Войти", (Consumer<LoginTest>) t -> {
                    MainPage page = new MainPage(t.driver);
                    page.openMainPage();
                    page.loginButtonClick();
                }},
                {"Переход с главной через Личный кабинет", (Consumer<LoginTest>) t -> {
                    MainPage page = new MainPage(t.driver);
                    page.openMainPage();
                    page.personalAccountButtonClick();
                }},
                {"Переход со страницы восстановления пароля", (Consumer<LoginTest>) t -> {
                    ResetPasswordPage page = new ResetPasswordPage(t.driver);
                    page.openResetPasswordPage();
                    page.loginButtonClick();
                }}
        });
    }

    @Before
    public void setUp() {
        driver = driverFactory.getDriver();
        loginPage = new LoginPage(driver);
    }

    @Test
    public void shouldOpenLoginPage() {
        scenario.accept(this);
        assertLoginPageOpened();
    }

    @Step("Проверяем, что открылась страница входа")
    private void assertLoginPageOpened() {
        assertTrue("Не открылась страница входа: " + scenarioName, loginPage.isLoginPageOpened());
    }
}