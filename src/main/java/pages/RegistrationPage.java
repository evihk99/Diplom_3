package pages;

import helpers.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    private final By nameInput = By.xpath("//form/fieldset[1]//input");
    private final By emailInput = By.xpath("//form/fieldset[2]//input");
    private final By passwordInput = By.xpath("//form/fieldset[3]//input");

    private final By registerButton = By.xpath("//button[normalize-space()='Зарегистрироваться']");
    private final By errorMessagePassword = By.xpath("//form/fieldset[3]//*[contains(@class,'input__error')]");
    private final By goToLoginLink = By.xpath("//a[@href='/login']");

    private final WebDriver driver;
    private final ElementActions actions;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    @Step("Открываем страницу регистрации")
    public RegistrationPage openRegisterPage() {
        driver.get(BASE_URL + "/register");
        return this;
    }

    @Step("Заполняем поля страницы регистрации")
    public RegistrationPage setPersonalData(String name, String email, String password) {
        actions.sendKeys(nameInput, name);
        actions.sendKeys(emailInput, email);
        actions.sendKeys(passwordInput, password, false); // пароль может маскироваться
        return this;
    }

    @Step("Нажимаем Зарегистрироваться")
    public RegistrationPage registerButtonClick() {
        actions.click(registerButton);
        return this;
    }

    @Step("Нажимаем Войти")
    public RegistrationPage goToLoginButtonClick() {
        actions.click(goToLoginLink);
        return this;
    }

    @Step("Ждём появления сообщения об ошибке пароля")
    public RegistrationPage waitForErrorMessage() {
        actions.waitForVisible(errorMessagePassword);
        return this;
    }

    @Step("Проверяем, что сообщение об ошибке отображается")
    public boolean isPasswordErrorDisplayed() {
        return driver.findElement(errorMessagePassword).isDisplayed();
    }
}