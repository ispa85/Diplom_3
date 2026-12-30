package pagesTest;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.RegisterPage;

import java.time.Duration;
import java.util.UUID;

import static org.junit.Assert.assertTrue;
import static utils.WebDriverFactory.create;

@RunWith(Parameterized.class)
public class RegisterPageTest {
    private WebDriver driver;
    private final String browser;
    private final String name;
    private final String email;
    private final String password;
    private final boolean expectSuccess;

    public RegisterPageTest(String browser, String name, String email, String password, boolean expectSuccess) {
        this.browser = browser;
        this.name = name;
        this.email = email;
        this.password = password;
        this.expectSuccess = expectSuccess;
    }

    @Parameterized.Parameters(name = "{0}: password={3}")
    public static Object[][] dataTest() {
        String uniqueEmail = "ispa85_" + UUID.randomUUID().toString().substring(0, 8) + "@yandex.ru";
        return new Object[][] {
                {"chrome", "Irina", uniqueEmail, "777yyy", true},
                {"chrome", "Irina", uniqueEmail, "777yy", false},
                {"yandex", "Irina", uniqueEmail, "777yyy", true},
                {"yandex", "Irina", uniqueEmail, "777yy", false}
        };
    }

    @Before
    public void setup() {
        driver = create(browser);
        driver.manage().window().maximize();
    }

    @Test
    public void registration() {
        driver.get("https://qa-stellarburgers.education-services.ru/register");
        for (WebElement input : driver.findElements(By.tagName("input"))) {
            System.out.println("type=" + input.getAttribute("type")
                    + " | placeholder=" + input.getAttribute("placeholder")
                    + " | name=" + input.getAttribute("name")
                    + " | class=" + input.getAttribute("class"));
        }


        new WebDriverWait(driver, Duration.ofSeconds(15)).until(
                webDriver -> ((JavascriptExecutor) webDriver)
                        .executeScript("return document.readyState").equals("complete"));

        System.out.println("URL: " + driver.getCurrentUrl());
        System.out.println("Title: " + driver.getTitle());

        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.fillRegistrationForm(name, email, password);
        registerPage.clickRegisterButton();

        if (expectSuccess) {
            driver.get("https://qa-stellarburgers.education-services.ru/login");
        } else {
            assertTrue("Ожидается сообщение о некорректном пароле",
                    registerPage.isPasswordErrorVisible());
        }
    }

    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

