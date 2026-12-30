package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ForgotPasswordPage {
    private final WebDriver driver;
    private final WebDriverWait wait;


    private static final By LOGIN_LINK =
            By.xpath("//a[.//text()[normalize-space()='Войти']]");
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Step("Открыть страницу восстановления пароля")
    public void open() {
        driver.get(BASE_URL + "/forgot-password");
        waitUntilOpened();
    }

    @Step("Ожидание открытия страницы восстановления пароля")
    public void waitUntilOpened() {
        wait.until(ExpectedConditions.urlContains("/forgot"));
    }

    @Step("Переход на страницу входа по ссылке «Войти»")
    public void clickLoginLink() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(LOGIN_LINK)).click();
        } catch (TimeoutException e) {
            acceptCookiesIfPresent();
            wait.until(ExpectedConditions.elementToBeClickable(LOGIN_LINK)).click();
        }
        wait.until(ExpectedConditions.urlContains("/login"));
    }

    @Step("Принятие cookies, если баннер присутствует")
    private void acceptCookiesIfPresent() {
        By cookieButton = By.className("App_CookieButton__3cvqF");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cookieButton)).click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieButton));
        } catch (TimeoutException ignored) {
        }
    }
}
