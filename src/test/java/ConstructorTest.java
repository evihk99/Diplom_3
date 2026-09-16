import driver.DriverFactory;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.ConstructorPage;

import static org.junit.Assert.assertTrue;

@Epic("Stellar Burgers UI")
@Feature("Переход по разделам конструктора")
public class ConstructorTest {

    @Rule
    public DriverFactory driverFactory = new DriverFactory();

    private WebDriver driver;
    private ConstructorPage constructorPage;

    @Before
    public void setUp() {
        driver = driverFactory.getDriver();
        constructorPage = new ConstructorPage(driver);
        constructorPage.openConstructorPage();
    }

    @Test
    @DisplayName("Переход к разделу Булки")
    @Description("При переходе к разделу он становится активным")
    public void shouldSwitchToBunsTab() {
        constructorPage
                .clickBunsTab()
                .clickSaucesTab()
                .clickBunsTab();

        assertTrue("Раздел Булки не активен", constructorPage.isBunsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу Соусы")
    @Description("При переходе к разделу он становится активным")
    public void shouldSwitchToSaucesTab() {
        constructorPage.clickSaucesTab();

        assertTrue("Раздел Соусы не активен", constructorPage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу Начинки")
    @Description("При переходе к разделу он становится активным")
    public void shouldSwitchToFillingsTab() {
        constructorPage.clickFillingsTab();

        assertTrue("Раздел Начинки не активен", constructorPage.isFillingsTabActive());
    }
}