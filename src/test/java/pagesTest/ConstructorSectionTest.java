package pagesTest;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.HomePage;

import static org.junit.Assert.assertTrue;
import static utils.WebDriverFactory.create;

public class ConstructorSectionTest {
    private WebDriver driver;
    private HomePage homePage;

    @Before
    public void setup() {
        driver = create(); // браузер выбирает фабрика: -Dbrowser -> $BROWSER -> config.properties -> chrome
        driver.manage().window().maximize();
        driver.get("https://qa-stellarburgers.education-services.ru/");
        homePage = new HomePage(driver);
    }

    @Test
    @DisplayName("Активация вкладки «Соусы»")
    public void saucesTabBecomesActive() {
        checkTabBecomesActive(homePage.tabSauces(), "Соусы");
    }

    @Test
    @DisplayName("Активация вкладки «Начинки»")
    public void fillingsTabBecomesActive() {
        checkTabBecomesActive(homePage.tabFillings(), "Начинки");
    }

    @Test
    @DisplayName("Активация вкладки «Булки»")
    public void bunsTabBecomesActive() {
        checkTabBecomesActive(homePage.tabBuns(), "Булки");
    }

    private void checkTabBecomesActive(By tab, String name) {
        homePage.clickTab(tab);
        assertTrue("Вкладка «" + name + "» не стала активной",
                homePage.isTabActive(tab));
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
