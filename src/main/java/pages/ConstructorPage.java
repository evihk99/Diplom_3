package pages;

import helpers.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ConstructorPage {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";

    // Вкладки разделов конструктора
    private final By bunsTab = By.xpath("//div[contains(@class,'tab_tab__')][.//span[normalize-space()='Булки']]");
    private final By saucesTab = By.xpath("//div[contains(@class,'tab_tab__')][.//span[normalize-space()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[contains(@class,'tab_tab__')][.//span[normalize-space()='Начинки']]");

    private final WebDriver driver;
    private final ElementActions actions;

    public ConstructorPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new ElementActions(driver);
    }

    @Step("Открываем главную страницу (конструктор)")
    public ConstructorPage openConstructorPage() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Переходим в раздел «Булки»")
    public ConstructorPage clickBunsTab() {
        actions.click(bunsTab);
        return this;
    }

    @Step("Переходим в раздел «Соусы»")
    public ConstructorPage clickSaucesTab() {
        actions.click(saucesTab);
        return this;
    }

    @Step("Переходим в раздел «Начинки»")
    public ConstructorPage clickFillingsTab() {
        actions.click(fillingsTab);
        return this;
    }

    @Step("Проверяем, что активен раздел «Булки»")
    public boolean isBunsTabActive() {
        return isTabActive(bunsTab);
    }

    @Step("Проверяем, что активен раздел «Соусы»")
    public boolean isSaucesTabActive() {
        return isTabActive(saucesTab);
    }

    @Step("Проверяем, что активен раздел «Начинки»")
    public boolean isFillingsTabActive() {
        return isTabActive(fillingsTab);
    }

    private boolean isTabActive(By tabLocator) {
        WebElement tab = driver.findElement(tabLocator);
        String classes = tab.getAttribute("class");
        return classes != null && classes.contains("tab_tab_type_current__");
    }
}