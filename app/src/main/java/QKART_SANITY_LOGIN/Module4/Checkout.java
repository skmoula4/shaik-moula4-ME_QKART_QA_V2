package QKART_SANITY_LOGIN.Module4;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout {
    RemoteWebDriver driver;
    String url = "https://qkart-qa-web.labs.crio.do/checkout";

    public Checkout(RemoteWebDriver driver) {
        this.driver = driver;
    }

    public void navigateToCheckout() {
        if (!this.driver.getCurrentUrl().equals(this.url)) {
            this.driver.get(this.url);
        }
    }

    /*
     * Return Boolean denoting the status of adding a new address
     */
    public Boolean addNewAddress(String addresString) {
        try {
            /*
             * Click on the "Add new address" button, enter the addressString in the address
             * text box and click on the "ADD" button to save the address
             */
            WebElement addNewAddressButton = driver.findElement(By.id("add-new-btn"));
            addNewAddressButton.click();

            WebElement AddressBox = driver.findElement(By.className("MuiOutlinedInput-input"));
            AddressBox.clear();
            AddressBox.sendKeys(addresString);
            driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();
            //List<WebElement> buttons = driver.findElements(By.className("css-177pwqq"));
            
                    WebDriverWait wait = new WebDriverWait(driver, 30);
                    wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(String.format(
                            "//*[@class='MuiTypography-root MuiTypography-body1 css-uckjdc-MuiTypography-root' and text()='%s']",
                            addresString))));
                    return true;
                
            
        } catch (Exception e) {
            System.out.println("Exception occurred while entering address: " + e.getMessage());
            return false;

        }
    }

    /*
     * Return Boolean denoting the status of selecting an available address
     */
    public Boolean selectAddress(String addressToSelect) {
        try {
            /*
             * Iterate through all the address boxes to find the address box with matching
             * text, addressToSelect and click on it
             */
            List<WebElement> addressRadioButtons =driver.findElements(By.xpath("//input[@name='address']"));
            
            for(WebElement address : addressRadioButtons){
                //System.out.println(address.getText());
               WebElement addressLable = address.findElement(By.xpath("./ancestor::div[./span]"));
               //System.out.println(addressLable.getText()); 
               if(addressLable.getText().equalsIgnoreCase(addressToSelect)){
                    address.click();
                    return true;
                }
            }

            System.out.println("Unable to find the given address");
            return false;
        } catch (Exception e) {
            System.out.println("Exception Occurred while selecting the given address: " + e.getMessage());
            return false;
        }

    }

    /*
     * Return Boolean denoting the status of place order action
     */
    // TODO: CRIO_TASK_MODULE_XPATH - M1_2 Update locators to use Xpath
    public Boolean placeOrder() {
        try {
            // Find the "PLACE ORDER" button and click on it
            WebElement placeOrderButton = driver.findElement(By.xpath("//button[normalize-space()='PLACE ORDER']"));
            placeOrderButton.click();
            return true;

        } catch (Exception e) {
            System.out.println("Exception while clicking on PLACE ORDER: " + e.getMessage());
            return false;
        }
    }

    /*
     * Return Boolean denoting if the insufficient balance message is displayed
     */
    public Boolean verifyInsufficientBalanceMessage() {
        try {
            WebElement alertMessage = driver.findElement(By.id("notistack-snackbar"));
            if (alertMessage.isDisplayed()) {
                if (alertMessage.getText().equals("You do not have enough balance in your wallet for this purchase")) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            System.out.println("Exception while verifying insufficient balance message: " + e.getMessage());
            return false;
        }
    }
}
