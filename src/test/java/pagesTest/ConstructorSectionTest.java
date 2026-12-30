package pagesTest;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.HomePage;

import static org.junit.Assert.assertTrue;
import static utils.WebDriverFactory.create;

@RunWith(Parameterized.class)
public class ConstructorSectionTest {
    private WebDriver driver;
    private final String browser;

    public ConstructorSectionTest(String browser) {
        this.browser = browser;
    }

    @Parameterized.Parameters(name = "{0}")
    public static Object[][] data() {
        return new Object[][] {
                {"chrome"},
                {"yandex"}
        };
    }

    @Before
    public void setup() {
        driver = create(browser);
        driver.manage().window().maximize();
    }

    @Test
    @DisplayName("Check the constructor")
    public void constructorSectionsSwitch() {
        driver.get("https://qa-stellarburgers.education-services.ru/");

        HomePage homePage = new HomePage(driver);

        // разделы, которые нужно проверить
        // Соусы → Начинки → Булки (возврат в исходный раздел)
        By[] tabs = new By[]{
                homePage.tabSauces(),
                homePage.tabFillings(),
                homePage.tabBuns()
        };
        String[] names = {"Соусы", "Начинки", "Булки"};

        for (int i = 0; i < tabs.length; i++) {
            homePage.clickTab(tabs[i]);
            assertTrue("Вкладка «" + names[i] + "» не стала активной",
                    homePage.isTabActive(tabs[i]));
        }

    }
        @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

