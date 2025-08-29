import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CartPage {
    private WebDriver driver;

    //Constructor
    public CartPage (WebDriver driver) {this.driver=driver;}
    private WebDriverWait wait;
    Duration waitTime = Duration.ofSeconds(30);

    //Locators
    private By nameProduct = By.xpath("//div[@class=\"table-responsive cart_info\"]//td[@class=\"cart_description\"]/h4");
    private By productPrice = By.xpath("//div[@class=\"table-responsive cart_info\"]//td[@class=\"cart_price\"]//p");
    private By totalPrice =By.xpath("//div[@class=\"table-responsive cart_info\"]//td[@class=\"cart_total\"]//p");


    //Assertions
    public void assertTotalPrice (String expectedTotalPrice) {
        //Assert Product Price
        String fullText = driver.findElement(totalPrice).getText();
        String[] price = fullText.split("\\s+");

        String actualTotalPrice = null;
        if (price.length > 1) {
            actualTotalPrice = price[1];
            System.out.println("Total Price Is: " + actualTotalPrice);
        }
        Assert.assertEquals(actualTotalPrice, expectedTotalPrice);
    }
}

