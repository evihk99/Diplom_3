package pages;

import helpers.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    private final By loginButton = By.xpath("//button[normalize-space()='Войти']");
    private final By emailInput = By.xpath("//label[normalize-space()='Email']/following::input[1]");
    private final By passwordInput = By.xpath("//label[normalize-space()='Пароль']/following::input[1]");

    private final WebDriver driver;
    private final ElementActions actions;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    @Step("Открываем страницу входа")
    public LoginPage openLoginPage() {
        driver.get(BASE_URL + "/login");
        return this;
    }

    @Step("Заполняем поля страницы входа")
    public LoginPage setPersonalData(String email, String password) {
        actions.sendKeys(emailInput, email);
        actions.sendKeys(passwordInput, password, false);
        return this;
    }

    @Step("Нажимаем Войти")
    public LoginPage loginButtonClick() {
        actions.click(loginButton);
        return this;
    }

    @Step("Проверяем, что открылась страница входа")
    public boolean isLoginPageOpened() {
        actions.waitForUrlContains("/login");
        return driver.getCurrentUrl().contains("/login");
    }

    @Step("Получаем токен после логина")
    public String getAccessTokenFromLocalStorage() {
        return new WebDriverWait(driver, DEFAULT_TIMEOUT)
                .until(webDriver -> {
                    String token = (String) ((JavascriptExecutor) webDriver)
                            .executeScript("return window.localStorage.getItem('accessToken');");
                    return token != null && !token.isEmpty() ? token : null;
                });
    }
}