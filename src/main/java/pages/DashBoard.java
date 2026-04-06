package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashBoard {

    WebDriver driver;
    Actions ac;
    WebDriverWait wait;

    public DashBoard(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        ac = new Actions(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @FindBy(xpath = "//img[contains(@src,'logo')]")
    WebElement flex;

    @FindBy(xpath = "//span[text()='Services']")
    WebElement services;

    @FindBy(xpath = "//span[text()='Visa Booking']")
    WebElement visabooking;

    // loader locator
    By loader = By.id("page-loader");

    // common wait
    public void waitForLoader() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
    }

    public void clickflex() {

        waitForLoader();

        wait.until(ExpectedConditions.elementToBeClickable(flex));
        flex.click();
    }

    public void clickservices() {

        waitForLoader();

        wait.until(ExpectedConditions.visibilityOf(services));
        ac.moveToElement(services).perform();
    }

    public void clickviva() {

        waitForLoader();

        wait.until(ExpectedConditions.visibilityOf(visabooking));
        ac.moveToElement(visabooking).click().perform();
    }
}