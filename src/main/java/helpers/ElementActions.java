package helpers;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.openqa.selenium.ElementClickInterceptedException;

import java.time.Duration;

/**
 * Утилита для универсальных действий с элементами.
 * Инкапсулирует ожидания и повторные попытки при StaleElementReferenceException,
 * характерных для React-страниц, которые перерисовывают DOM.
 */
public class ElementActions {

    private static final int DEFAULT_ATTEMPTS = 3;
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    private final WebDriver driver;

    public ElementActions(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Универсальный ввод текста: ждёт кликабельности, кликает, очищает и вводит.
     * Повторяет попытку при StaleElementReferenceException.
     * Проверяет, что значение действительно попало в поле.
     */
    public void sendKeys(By locator, String text) {
        sendKeys(locator, text, true);
    }

    /**
     * Вариант с возможностью отключить проверку значения.
     * Полезен для полей пароля, где фронтенд может маскировать value.
     */
    public void sendKeys(By locator, String text, boolean verifyValue) {
        for (int attempt = 0; attempt < DEFAULT_ATTEMPTS; attempt++) {
            try {
                WebElement field = new WebDriverWait(driver, DEFAULT_TIMEOUT)
                        .until(ExpectedConditions.elementToBeClickable(locator));
                field.click();
                field.clear();
                field.sendKeys(text);
                if (!verifyValue || text.equals(field.getAttribute("value"))) {
                    return;
                }
            } catch (StaleElementReferenceException ignored) {
            }
        }
        throw new AssertionError("Не удалось ввести текст в поле: " + locator);
    }

    /**
     * Клик с ожиданием кликабельности и ретраем при StaleElementReferenceException.
     */
    public void click(By locator) {
        for (int attempt = 0; attempt < DEFAULT_ATTEMPTS; attempt++) {
            try {
                WebElement element = new WebDriverWait(driver, DEFAULT_TIMEOUT)
                        .until(ExpectedConditions.elementToBeClickable(locator));
                element.click();
                return;
            } catch (ElementClickInterceptedException e) {
                try {
                    WebElement element = driver.findElement(locator);
                    new Actions(driver)
                            .moveToElement(element)
                            .click()
                            .perform();
                    return;
                } catch (StaleElementReferenceException ignored) {
                }
            } catch (StaleElementReferenceException ignored) {
            }
        }
        throw new AssertionError("Не удалось кликнуть по элементу: " + locator);
    }

    /**
     * Ожидание видимости элемента.
     */
    public WebElement waitForVisible(By locator) {
        return new WebDriverWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Ожидание появления URL с заданной подстрокой.
     */
    public void waitForUrlContains(String fragment) {
        new WebDriverWait(driver, DEFAULT_TIMEOUT)
                .until(ExpectedConditions.urlContains(fragment));
    }
}