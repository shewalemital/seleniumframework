package Pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {

    WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    By backpack = By.id("add-to-cart-sauce-labs-backpack");

    public void addProduct() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(backpack));

        wait.until(
                ExpectedConditions.elementToBeClickable(backpack));

        driver.findElement(backpack).click();
    }
}