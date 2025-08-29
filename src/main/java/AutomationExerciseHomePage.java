import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;

public class AutomationExerciseHomePage {
    private WebDriver driver;
    private JavascriptExecutor jsExec;

    //Constructor
    public AutomationExerciseHomePage (WebDriver driver) {
        this.driver=driver;
        jsExec = (JavascriptExecutor) driver;
    }

    //Locators
    private By viewProduct = By.xpath("//div[descendant::p[contains(text(),\"Blue Top\")] and @class=\"product-image-wrapper\"]//li//a");
    //Actions
    public void navigateToUrl(String uRL){
        driver.get(uRL);
    }


    public void clickViewProuductButton(){
        //scroll
        //WebElement scroll = driver.findElement(By.xpath("//a[@href=\"/product_details/4\"]"));
        //jsExec.executeScript("window.scrollBy(0,400)");
        //Actions actions = new Actions(driver);
        //actions.moveToElement(scroll).perform();

        /*WebElement footer = driver.findElement(viewProduct);
        WheelInput.ScrollOrigin scrollOrigin = WheelInput.ScrollOrigin.fromElement(footer, 0, 100);
        new Actions(driver)
                .scrollFromOrigin(scrollOrigin,0, 200)
                .perform();
        */
        WebElement viewProductBouton = driver.findElement(viewProduct);
        String scrollElementIntoMiddle = "var viewPortHeight = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);"
                + "var elementTop = arguments[0].getBoundingClientRect().top;"
                + "window.scrollBy(0, elementTop - (viewPortHeight / 2));";

        ((JavascriptExecutor) driver).executeScript(scrollElementIntoMiddle, viewProductBouton);

        driver.findElement(viewProduct).findElement(viewProduct).click();
    }

}
