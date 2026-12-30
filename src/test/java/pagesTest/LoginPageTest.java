package pagesTest;

import api.UserClient;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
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

import java.util.UUID;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static utils.WebDriverFactory.create;

@RunWith(Parameterized.class)
public class LoginPageTest {
    private static final String NAME = "Irina";
    private static final String PASSWORD = "777yyy";

    private WebDriver driver;
    private String email;
    private String accessToken;
    private final String password;
    private final boolean expectSuccess;

    public LoginPageTest(String password, boolean expectSuccess) {
        this.password = password;
        this.expectSuccess = expectSuccess;
    }

    @Parameterized.Parameters(name = "password={0}")
    public static Object[][] dataTest() {
        return new Object[][] {
                {PASSWORD, true},    // валидные данные — юзер реально создан через API
                {"wrong",  false}    // неверный пароль у того же созданного юзера
        };
    }

    @Before
    public void setup() {
        // 1. Пользователь создаётся через API, а не через UI
        email = "ispa85_" + UUID.randomUUID().toString().substring(0, 8) + "@yandex.ru";
        Response response = UserClient.register(email, PASSWORD, NAME);
        assertEquals("Пользователь не создан через API: " + response.asString(),
                200, response.getStatusCode());
        accessToken = response.jsonPath().getString("accessToken");

        // 2. Браузер выбирает фабрика: -Dbrowser -> $BROWSER -> config.properties -> chrome
        driver = create();
        driver.manage().window().maximize();
    }

    @Test
    @DisplayName("Login by SignIn Button")
    public void loginSignIn() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.clickSignInButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(email, password);
        loginPage.clickLoginButton();

        if (expectSuccess) {
            assertTrue("После входа не видна ссылка на личный кабинет",
                    loginPage.isProfileLinkVisible());
        } else {
            assertTrue("После неудачного входа должны остаться на /login",
                    loginPage.isStillOnLoginPage());
        }
    }

    @Test
    @DisplayName("Login by Account Button")
    public void loginAccount() {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.clickAccountButton();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(email, password);
        loginPage.clickLoginButton();

        if (expectSuccess) {
            assertTrue("После входа не видна ссылка на личный кабинет",
                    loginPage.isProfileLinkVisible());
        } else {
            assertTrue("После неудачного входа должны остаться на /login",
                    loginPage.isStillOnLoginPage());
        }
    }

    @Test
    @DisplayName("Login via register page and link SignIn")
    public void loginViaRegisterPage() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(email, password);
        loginPage.clickLoginButton();

        if (expectSuccess) {
            assertTrue("После входа не видна ссылка на личный кабинет",
                    loginPage.isProfileLinkVisible());
        } else {
            assertTrue("После неудачного входа должны остаться на /login",
                    loginPage.isStillOnLoginPage());
        }
    }

    @Test
    @DisplayName("Login via link Forgot Password")
    public void loginViaForgotPasswordPage() {
        ForgotPasswordPage forgotPage = new ForgotPasswordPage(driver);
        forgotPage.open();
        forgotPage.clickLoginLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.fillLoginForm(email, password);
        loginPage.clickLoginButton();

        if (expectSuccess) {
            assertTrue("После входа не видна ссылка на личный кабинет",
                    loginPage.isProfileLinkVisible());
        } else {
            assertTrue("После неудачного входа должны остаться на /login",
                    loginPage.isStillOnLoginPage());
        }
    }

    @After
    public void teardown() {
        // 1. Удаляем созданного через API пользователя
        UserClient.delete(accessToken);
        // 2. Закрываем браузер
        if (driver != null) {
            driver.quit();
        }
    }
}
