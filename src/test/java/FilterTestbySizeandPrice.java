import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FilterTestbySizeandPrice {
    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            driver.get("https://www.saucedemo.com/");
            pause(500);

            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            pause(500);
            driver.findElement(By.id("login-button")).click();


        Select filterDropdown = new Select(driver.findElement(By.className("product_sort_container")));
        pause(500);
        filterDropdown.selectByValue("lohi");
        pause(500);


        List<WebElement> products = driver.findElements(By.className("inventory_item"));
            for (WebElement product : products) {
                String name = product.findElement(By.className("inventory_item_name")).getText();
                String price = product.findElement(By.className("inventory_item_price")).getText();
                System.out.println(name + " - " + price);
            }


            pause(500);

            List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price"));
            List<Double> actualPrices = new ArrayList<>();
            for (WebElement el : priceElements) {
                actualPrices.add(Double.parseDouble(el.getText().replace("$", "")));
            }

            pause(1500);

            List<Double> expectedPrices = new ArrayList<>(actualPrices);
            Collections.sort(expectedPrices);

            boolean sortedCorrectly = actualPrices.equals(expectedPrices);
            pause(1500);

            System.out.println("Price filter applied correctly (Low → High): " + sortedCorrectly);
            System.out.println("Sorted product prices: " + actualPrices);


            driver.quit();
        }
    }



