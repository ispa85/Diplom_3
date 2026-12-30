package pagesTest;

import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import pages.ForgotPasswordPage;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static utils.WebDriverFactory.create;

@RunWith(Parameterized.class)
public class LoginPageTest {
    private WebDriver driver;
    private final String browser;
    private final String email;
    private final String password;
    private final boolean expectSuccess;

    public LoginPageTest(String browser, String email, String password, boolean expectSuccess) {
        this.browser = browser;
        this.email = email;
        this.password = password;
        this.expectSuccess = expectSuccess;
    }

    @Parameterized.Parameters(name = "{0}: {1}")
    public static Object[][] dataTest() {
        return new Object[][] {
                {"chrome", "ispa85@yandex.ru",  "777yyy", true},   // валидные данные
                {"chrome", "ispa85@yandex.ru",  "wrong",  false},  // неверный пароль
                {"yandex", "ispa856@yandex.ru", "777yyy", true},
                {"yandex", "ispa856@yandex.ru", "wrong",  false}
        };
    }

    @Before
    public void setup() {
        driver = create(browser);
        driver.manage().window().maximize();
    }

    @Test
    @DisplayName("Login by SignIn Button")
    public void loginSignIn() {
        // 1. открываем главную
        driver.get("https://qa-stellarburgers.education-services.ru/");
        HomePage homePage = new HomePage(driver);

        // 2. нажимаем «Войти в аккаунт»
        homePage.clickSignInButton();

        // 3. попадаем на форму логина и заполняем её
        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(email, password);
        loginPage.clickLoginButton();

        if (expectSuccess) {
            // после успешного входа оказываемся в личном кабинете
            assertTrue(
                    "После входа не видна ссылка на личный кабинет",
                    loginPage.isProfileLinkVisible());
        } else {
            assertEquals("URL должен остаться на /login",
                    "https://qa-stellarburgers.education-services.ru/login",
                    driver.getCurrentUrl());
        }
    }

    @Test
    @DisplayName("Login by AccountButton")
    public void loginAccount() {
        // 1. открываем главную
        driver.get("https://qa-stellarburgers.education-services.ru/");
        HomePage homePage = new HomePage(driver);

        // 2. нажимаем «Личный кабинет»
        homePage.clickSignInButton();

        // 3. попадаем на форму логина и заполняем её
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitUntilOpened();
        loginPage.dumpInputs();
        loginPage.fillLoginForm(email, password);
        loginPage.clickLoginButton();

        if (expectSuccess) {
            // после успешного входа оказываемся в личном кабинете
            assertTrue(
                    "После входа не видна ссылка на личный кабинет",
                    loginPage.isProfileLinkVisible());
        } else {
            assertEquals("URL должен остаться на /login",
                    "https://qa-stellarburgers.education-services.ru/login",
                    driver.getCurrentUrl());
        }
    }

    @Test
    @DisplayName("Login via register page and link SignIn")
    public void loginViaRegisterPage() {
        // 1. открываем страницу регистрации
        driver.get("https://qa-stellarburgers.education-services.ru/register");
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.waitUntilOpened();

        // 2. нажимаем ссылку «Войти» — попадаем на форму логина
        registerPage.clickLoginLink();

        // 3. заполняем форму и входим
        LoginPage loginPage = new LoginPage(driver);
        loginPage.dumpInputs();
        loginPage.fillLoginForm(email, password);
        loginPage.clickLoginButton();

        if (expectSuccess) {
            assertTrue("После входа не видна ссылка на личный кабинет",
                    loginPage.isProfileLinkVisible());
        } else {
            // при неверном пароле остаёмся на форме логина
            assertTrue("После неудачного входа должны остаться на /login",
                    driver.getCurrentUrl().contains("/login"));
        }
    }




    @Test
    @DisplayName("Login via link Forgot Password")
    public void loginViaForgotPasswordPage() {
        // 1. открываем страницу восстановления пароля
        driver.get("https://qa-stellarburgers.education-services.ru/forgot-password");



        ForgotPasswordPage forgotPage = new ForgotPasswordPage(driver);
        forgotPage.waitUntilOpened();

        // 2. нажимаем ссылку «Войти» — попадаем на форму логина
        forgotPage.clickLoginLink();

        // 3. заполняем форму и входим
        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(email, password);
        loginPage.clickLoginButton();

        if (expectSuccess) {
            assertTrue("После входа не видна ссылка на личный кабинет",
                    loginPage.isProfileLinkVisible());
        } else {
            // при неверном пароле остаёмся на форме логина
            assertTrue("После неудачного входа должны остаться на /login",
                    driver.getCurrentUrl().contains("/login"));
        }
    }


    @After
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

