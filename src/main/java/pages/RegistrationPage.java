package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegistrationPage{

    // Локаторы полей ввода
    private final By nameInput = By.xpath("//form/fieldset[1]//input");
    private final By emailInput = By.xpath("//form/fieldset[2]//input");
    private final By passwordInput = By.xpath("//form/fieldset[3]//input");

    private final By registerButton = By.xpath("//button[normalize-space()='Зарегистрироваться']");

    private final By errorMessagePassword = By.cssSelector(".input__error");


    @Step("Заполняем name")
    public void sendKeysNameInput(String name) {
        driver.findElement(nameInput).click();
        driver.findElement(nameInput).sendKeys(name);
    }

    @Step("Заполняем email")
    public void sendKeysEmailInput(String email) {
        driver.findElement(emailInput).click();
        driver.findElement(emailInput).sendKeys(email);
    }

    @Step("Заполняем password")
    public void sendKeysPasswordInput(String password) {
        driver.findElement(passwordInput).click();
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step("Заполняем поля страницы регистрации")
    public void setPersonalData(String name, String email, String password) {
        sendKeysNameInput(name);
        sendKeysEmailInput(email);
        sendKeysPasswordInput(password);
    }

    @Step("Нажимаем Зарегистрироваться")
    public void registerButtonClick() {
        driver.findElement(registerButton).click();
    }

    // Драйвер
    private WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Проверяем, открылась ли страница входа")
    public boolean isLoginPageOpened() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlToBe("https://stellarburgers.education-services.ru/login"));
        return driver.getCurrentUrl().equals("https://stellarburgers.education-services.ru/login");
    }

    @Step("Открываем страницу регистрации")
    public void openRegisterPage() {
        driver.get("https://stellarburgers.education-services.ru/register");
    }

    public void waitForErrorMessage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(errorMessagePassword));
    }

    @Step("Получаем сообщение об ошибке")
    public String getPasswordErrorText() {
        return driver.findElement(errorMessagePassword).getText();
    }
}
