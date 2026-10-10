package QKART_SANITY_LOGIN.Module1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout {
    RemoteWebDriver driver;
    String url = "https://qkart-qa-web.labs.crio.do/checkout";
    public static WebDriverWait wait;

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
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 05: MILESTONE 4
            /*
             * Click on the "Add new address" button, enter the addressString in the address
             * text box and click on the "ADD" button to save the address
             */
<<<<<<< ours
            WebElement addNewAddressbutton= driver.findElement(By.xpath("//button[normalize-space()='Add new address']"));
            addNewAddressbutton.click();
            WebElement newAddress = driver.findElement(By.xpath("//textarea[contains(@placeholder,'Enter your complete address')]"));
           // WebElement newAddress= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[contains(@placeholder,'Enter your complete address')]")));
            newAddress.sendKeys(addresString);
            driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

            return true;
=======
            return false;
>>>>>>> theirs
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
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 05: MILESTONE 4
            /*
             * Iterate through all the address boxes to find the address box with matching
             * text, addressToSelect and click on it
             */
           // Thread.sleep(2000);
            List<WebElement> addressRadioButtons =driver.findElements(By.xpath("//input[@name='address']"));
            
            for(WebElement address : addressRadioButtons){
                System.out.println(address.getText());
               WebElement addressLable = address.findElement(By.xpath("./ancestor::div[./span]"));
               System.out.println(addressLable.getText()); 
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
    public Boolean checkOutContent(List<String> productName){
        
        try{

            List<WebElement> cartItems = driver.findElements(By.cssSelector(".css-1gjj37g"));
            boolean flag =false;
            for(int i=0; i<cartItems.size();i++){
                if(cartItems.get(i).getText().contains(productName.get(i))){
                    flag=true;
                }else {
                    flag=false;
                    break;
                }
            }
            if(!flag){
            System.out.println("Content on cart page is not correct");
            }else{
                System.out.println("Content on cart page is correct");
            }
            return flag;
        }catch(Exception e){
            System.out.println("Exception Occered while validating the cart content" + e.getMessage());
            return false;
        }
    }

    /*
     * Return Boolean denoting the status of place order action
     */
    public Boolean placeOrder() {
        try {
<<<<<<< ours
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 05: MILESTONE 4
            // Find the "PLACE ORDER" button and click on it
            WebElement placeOrderButton = driver.findElement(By.xpath("//button[normalize-space()='PLACE ORDER']"));
            placeOrderButton.click();
            return true;
=======
            return false;
>>>>>>> theirs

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
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 07: MILESTONE 6
            WebElement insuffiElement = driver.findElement(By.xpath("//*[contains(text(),'You do not have enough balance in your wallet for this purchase')]"));
            String insuffiMessage = insuffiElement.getText();
            if(insuffiMessage.equalsIgnoreCase("You do not have enough balance in your wallet for this purchase")){
                
                return true;
            }
            return false;
        } catch (Exception e) {
            System.out.println("Exception while verifying insufficient balance message: " + e.getMessage());
            return false;
        }
    }
}
