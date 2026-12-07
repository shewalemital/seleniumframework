

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    By checkoutBtn = By.id("checkout");
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By zipCode = By.id("postal-code");
    By continueBtn = By.id("continue");
    By finishBtn = By.id("finish");
    By successMessage =
            By.className("complete-header");

    public void clickCheckout() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.elementToBeClickable(checkoutBtn));

        driver.findElement(checkoutBtn).click();
    }

    public void enterFirstName(String fname) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstName));

        driver.findElement(firstName)
                .sendKeys(fname);
    }

    public void enterLastName(String lname) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(lastName));

        driver.findElement(lastName)
                .sendKeys(lname);
    }

    public void enterZipCode(String zip) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(zipCode));

        driver.findElement(zipCode)
                .sendKeys(zip);
    }

    public void clickContinue() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.elementToBeClickable(continueBtn));

        driver.findElement(continueBtn).click();
    }

    public void clickFinish() {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(20));

        wait.until(
                ExpectedConditions.elementToBeClickable(finishBtn));

        driver.findElement(finishBtn).click();
    }
    public String getSuccessMessage() {

        return driver.findElement(successMessage).getText();

    }

}