package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

    public class ForgotPasswordPage {
        private final WebDriver driver;
        private final WebDriverWait wait;

        // ссылка «Войти» под формой восстановления пароля
        private static final By LOGIN_LINK =
                By.xpath("//a[.//text()[normalize-space()='Войти']]");

        public ForgotPasswordPage(WebDriver driver) {
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        }

        public void waitUntilOpened() {
            wait.until(ExpectedConditions.urlContains("/forgot"));
        }

        public void clickLoginLink() {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(LOGIN_LINK)).click();
            } catch (TimeoutException e) {

                acceptCookiesIfPresent();
                wait.until(ExpectedConditions.elementToBeClickable(LOGIN_LINK)).click();
            }
            wait.until(ExpectedConditions.urlContains("/login"));
        }

        private void acceptCookiesIfPresent() {
            By cookieButton = By.className("App_CookieButton__3cvqF");
            try {
                wait.until(ExpectedConditions.elementToBeClickable(cookieButton)).click();
                wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieButton));
            } catch (TimeoutException ignored) {

            }
        }
    }


