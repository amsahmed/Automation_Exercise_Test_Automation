import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BlueTopProductPage {

    private WebDriver driver;

    //Constructor
    public BlueTopProductPage(WebDriver driver) {this.driver=driver;}
    private WebDriverWait wait;
    Duration waitTime = Duration.ofSeconds(30);

    //Locators
    private By nameProduct = By.xpath("//div[@class=\"product-information\"]//h2//span");
    private By productPrice = By.xpath("//div[@class=\"product-information\"]//span//span");
    private By addToCart = By.xpath("//div[@class=\"product-information\"]//button");
    private By quantityBox = By.xpath("//div[@class=\"product-information\"]//span//input[@id=\"quantity\"]");
    private By viewCart =By.xpath("//div[@class=\"modal-body\"]//a");


    //Assertions
    public void nameProductIsDisplayed (String expectedProductName){
        //Assert Product Name
        String actualProductName = driver.findElement(nameProduct).getText();
        //boolean nameProductState = driver.findElement(nameProduct).isDisplayed();
        //Assert.assertTrue(nameProductState);
        Assert.assertEquals(actualProductName,expectedProductName);

    }
    public void assertProductPrice (String expectedProductPrice){
        //Assert Product Price
        String fullText = driver.findElement(productPrice).getText();
        String[] price = fullText.split("\\s+");

        if (price.length > 1) {
            String actualProductPrice = price[1];
            System.out.println("Price is: " + actualProductPrice);
            Assert.assertEquals(actualProductPrice,expectedProductPrice);
        }
    }

    public void assertColorAddToCart(String exepectedColor){
        //Assert Add To Cart  Color
        String colorAddToCart = driver.findElement(addToCart).getCssValue("background");
        //String actualColorAddToCart = Color.fromString(colorAddToCart).asHex();
        System.out.println(colorAddToCart);
        Assert.assertEquals(colorAddToCart,exepectedColor);
    }

    public void enterQuantity (String quantity){
        driver.findElement(quantityBox).clear();
        driver.findElement(quantityBox).sendKeys(quantity);
    }

    public void clickAddToCart (){
        driver.findElement(addToCart).findElement(addToCart).click();
    }

    public void goToViewCart (){
        wait = new WebDriverWait(driver,waitTime);
        WebElement clickableElement = wait.until(ExpectedConditions.elementToBeClickable(viewCart));
        driver.findElement(viewCart).click();
    }



}
