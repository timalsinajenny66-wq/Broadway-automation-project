import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Map;

public class PerformCheckout {

    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        options.addArguments("--disable-save-password-bubble");
        options.setExperimentalOption("prefs", Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false
        ));

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            // LOGIN
            driver.get("https://www.saucedemo.com/");
            pause(1000);

            wait.until(ExpectedConditions.elementToBeClickable(By.id("user-name")))
                    .sendKeys("standard_user");
            pause(500);

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");
            pause(500);

            driver.findElement(By.id("login-button")).click();
            pause(1500);

            // INVENTORY
            wait.until(ExpectedConditions.urlContains("inventory"));
            pause(1000);

            // ADD ITEM
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("add-to-cart-sauce-labs-backpack"))).click();
            pause(1000);

            driver.findElement(By.className("shopping_cart_link")).click();
            pause(1500);

            // CHECKOUT STEP ONE
            wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout"))).click();
            pause(1000);

            wait.until(ExpectedConditions.elementToBeClickable(By.id("first-name")))
                    .sendKeys("John");
            pause(500);

            driver.findElement(By.id("last-name")).sendKeys("Doe");
            pause(500);

            driver.findElement(By.id("postal-code")).sendKeys("12345");
            pause(1000);

            driver.findElement(By.id("continue")).click();
            pause(1500);

            // CHECKOUT STEP TWO
            wait.until(ExpectedConditions.urlContains("checkout-step-two"));
            pause(1000);

            driver.findElement(By.id("finish")).click();
            pause(1500);

            // CONFIRMATION
            WebElement confirmation =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.className("complete-header")));

            System.out.println("✅ " + confirmation.getText());
            pause(3000); // let human see success page

        } finally {
            driver.quit();
        }
    }
}
