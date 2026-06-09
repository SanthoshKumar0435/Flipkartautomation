package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class FlipkartPage {

    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @FindBy(xpath = "//span[text()='✕']")
    WebElement closePopup;


    @FindBy(xpath = "//input[@type='text']")
    WebElement searchBox;

    @FindBy(xpath = "//div[contains(@class,'hZ3P6w DeU9vF')]")
    List<WebElement> prices;

    @FindBy(xpath = "//div[contains(@class,'jVLYlZ')]")
    WebElement priceSlider;

    @FindBy(xpath = "//div[text()='Operating System Version Name']")
    WebElement osVersion;

    @FindBy(xpath = "//span[text()='12 MORE']")
    WebElement moreOption;

    @FindBy(xpath = "//div[text()='Pie']")
    WebElement pieOption;

    @FindBy(xpath = "//div[text()='Newest First']")
    WebElement newestFirst;

    @FindBy(xpath = "//div[contains(@class,'RG5Slk')]")
    List<WebElement> mobileNames;

    @FindBy(xpath = "//div[contains(@class,'hZ3P6w DeU9vF')]")
    List<WebElement> mobilePrices;

    public FlipkartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }


    public void closePopup() {
        wait.until(ExpectedConditions.elementToBeClickable(closePopup)).click();
    }


    public void searchProduct(String text) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.clear();
        searchBox.sendKeys(text);
        searchBox.sendKeys(Keys.ENTER);
    }


    public boolean validatePrice() {

        wait.until(ExpectedConditions.visibilityOfAllElements(prices));

        for (WebElement price : prices) {

            int amount = Integer.parseInt(
                    price.getText().replaceAll("[^0-9]", "")
            );

            if (amount > 15000) {
                System.out.println("Some mobiles are greater than 15000");
                return false;
            }
        }

        System.out.println("All mobiles are less than 15000");
        return true;
    }


    public void moveSlider() {

       wait.until(ExpectedConditions.visibilityOf(priceSlider));

       WebElement old = prices.get(0);

       Actions actions = new Actions(driver);

       actions.clickAndHold(priceSlider)
               .moveByOffset(-180, 0)
               .pause(Duration.ofMillis(500))
               .release()
               .perform();


       wait.until(ExpectedConditions.stalenessOf(old));

       System.out.println("Slider moved & results refreshed");
   }


    public void applyFilters() {

        wait.until(ExpectedConditions.elementToBeClickable(osVersion));
        js.executeScript("arguments[0].click();", osVersion);

        wait.until(ExpectedConditions.elementToBeClickable(moreOption));
        js.executeScript("arguments[0].click();", moreOption);

        wait.until(ExpectedConditions.elementToBeClickable(pieOption));
        js.executeScript("arguments[0].click();", pieOption);

        System.out.println("Pie selected successfully");
    }



    public void sortByNewest() {


        WebElement old = mobileNames.get(0);

        wait.until(ExpectedConditions.visibilityOf(newestFirst));

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                newestFirst
        );

        wait.until(ExpectedConditions.elementToBeClickable(newestFirst));

        js.executeScript("arguments[0].click();", newestFirst);

        wait.until(ExpectedConditions.stalenessOf(old));

        PageFactory.initElements(driver, this);

        System.out.println("Sorted successfully");
    }



   public void printMobiles() {
        wait.until(ExpectedConditions.visibilityOfAllElements(mobileNames));

        for (int i = 0; i < 5; i++) {
            System.out.println(
                    mobileNames.get(i).getText() + " - " +
                            mobilePrices.get(i).getText()
            );
        }
    }

    public boolean validateFirstMobile() {

        int price = Integer.parseInt(
                mobilePrices.get(0).getText().replaceAll("[^0-9]", "")
        );

        if (price < 30000) {
            System.out.println("First mobile < 30000");
            return true;
        } else {
            System.out.println("First mobile > 30000");
            return false;
        }
    }}
