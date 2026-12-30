package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class LoginPage {
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By EMAIL_FIELD = By.xpath("//input[@name='name' and @type='text']");
    private static final By PASSWORD_FIELD = By.xpath("//input[@name='Пароль' and @type='password']");

    private static final By LOGIN_BUTTON   = By.xpath("//button[text()='Войти']");
    private static final By PROFILE_LINK   = By.xpath("//a[contains(@href, '/account')]");
    private static final By COOKIE_ACCEPT = By.className("App_CookieButton__3cvqF");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Открыть страницу входа")
    public void open() {
        driver.get(BASE_URL + "/login");
        waitUntilOpened();
    }

    @Step("Заполнить поле «Email»")
    public void setEmail(String email) {
        acceptCookiesIfPresent();
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD)).sendKeys(email);
    }

    @Step("Заполнить поле «Пароль»")
    public void setPassword(String password) {
        acceptCookiesIfPresent();
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD)).sendKeys(password);
    }

    @Step("Заполнить форму входа")
    public void fillLoginForm(String email, String password) {
        acceptCookiesIfPresent();

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_FIELD));
        emailField.clear();
        emailField.sendKeys(email);

        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD_FIELD));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    @Step("Нажать кнопку «Войти»")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();
    }

    @Step("Проверить, что видна ссылка на личный кабинет")
    public boolean isProfileLinkVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(PROFILE_LINK)).isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить, что пользователь остался на странице входа")
    public boolean isStillOnLoginPage() {
        return driver.getCurrentUrl().contains("/login");
    }

    @Step("Принять cookies, если баннер присутствует")
    private void acceptCookiesIfPresent() {
        try {
            // ждём кнопку «Принять» до 3 секунд (не блокируем весь тест)
            WebElement cookieBtn = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(COOKIE_ACCEPT));
            cookieBtn.click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            // баннера нет — ничего не делаем, продолжаем тест
        }
    }

    @Step("Ожидание открытия страницы входа")
    public void waitUntilOpened() {
        wait.until(driver -> {
            String url = driver.getCurrentUrl();
            return url != null && url.contains("/login");
        });
    }
}
