import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class  AdditemstotheCart{
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();
            driver.get("https://www.saucedemo.com/");

            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
            driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();


            WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
            System.out.println("Cart badge shows: " + cartBadge.getText());


            driver.findElement(By.className("shopping_cart_link")).click();


            List<WebElement> cartItems = driver.findElements(By.className("inventory_item_name"));
            System.out.println("Items in cart:");
            for (WebElement item : cartItems) {
                System.out.println(" - " + item.getText());
            }


            driver.findElement(By.id("checkout")).click();


            driver.findElement(By.id("first-name")).sendKeys("John");
            driver.findElement(By.id("last-name")).sendKeys("Doe");
            driver.findElement(By.id("postal-code")).sendKeys("12345");

            driver.findElement(By.id("continue")).click();

            driver.findElement(By.id("finish")).click();

            WebElement confirmation = driver.findElement(By.className("complete-header"));
            System.out.println("Checkout confirmation: " + confirmation.getText());


            driver.quit();
        }
    }

