package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final By loginButton = By.xpath("//button[normalize-space()='Войти']");

    private final By emailInput = By.xpath("//label[normalize-space()='Email']/following::input[1]");
    private final By passwordInput = By.xpath("//label[normalize-space()='Пароль']/following::input[1]");

    // Драйвер
    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открываем страницу входа")
    public void openLoginPage() {
        driver.get("https://stellarburgers.education-services.ru/login");
    }

    @Step("Нажимаем Войти")
    public void loginButtonClick() {
        driver.findElement(loginButton).click();
    }

    private void safeSendKeys(By locator, String text) {
        for (int i = 0; i < 3; i++) {
            try {
                WebElement field = new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.elementToBeClickable(locator));
                field.clear();
                field.sendKeys(text);
                if (text.equals(field.getAttribute("value"))) {
                    return;
                }
            } catch (StaleElementReferenceException ignored) {
            }
        }
        throw new AssertionError("Не удалось ввести текст в поле: " + locator);
    }

    @Step("Заполняем email")
    public void sendKeysEmailInput(String email) {
        safeSendKeys(emailInput, email);
    }

    @Step("Заполняем password")
    public void sendKeysPasswordInput(String password) {
        driver.findElement(passwordInput).click();
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step("Заполняем поля страницы входа")
    public void setPersonalData(String name, String email, String password) {
        sendKeysEmailInput(email);
        sendKeysPasswordInput(password);
    }

    @Step("Получаем токен после логина")
    public String getAccessTokenFromLocalStorage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(webDriver -> {
                    String token = (String) ((JavascriptExecutor) webDriver)
                            .executeScript("return window.localStorage.getItem('accessToken');");
                    return token != null && !token.isEmpty();
                });

        return (String) ((JavascriptExecutor) driver)
                .executeScript("return window.localStorage.getItem('accessToken');");
    }
}
