package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class SubscriptionPage {
    WebDriver driver;
    WebDriverWait wait;

    public void openSubscription() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='Subscription']"))).click();
    }

    public SubscriptionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void clickWithRetry(String text) {
        for (int attempt = 1; attempt <= 5; attempt++) {
            try {
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//*[normalize-space()='" + text + "']"))).click();
                return;
            } catch (org.openqa.selenium.StaleElementReferenceException
                     | org.openqa.selenium.ElementClickInterceptedException e) {
                System.out.println("محاولة " + attempt + " على " + text + " فشلت، بنعيد");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {
                }
            }
        }
        throw new IllegalStateException("مش قادر يدوس على " + text);
    }

    public void signOut() {
        clickWithRetry("Profile");

        org.openqa.selenium.WebElement signOutBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//*[normalize-space()='Sign Out']")));
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", signOutBtn);

        clickWithRetry("Sign Out");
    }

    public boolean isPlanActive() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='Package21']")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[normalize-space()='active']")));
        return true;
    }
}