package QKART_SANITY_LOGIN.Module1;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResult {
    WebElement parentElement;

    public SearchResult(WebElement SearchResultElement) {
        this.parentElement = SearchResultElement;
    }

    /*
<<<<<<< ours
     * Return title of the parentElement denoting the card content section of a search result
     */
    public String getTitleofResult() {
        String titleOfSearchResult = "";
        // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 03: MILESTONE 1
        // Find the element containing the title (product name) of the search result and
        // assign the extract title text to titleOfSearchResult
        WebElement titleElement = parentElement.findElement(
                By.xpath("//p[@class='MuiTypography-root MuiTypography-body1 css-uckjdc-MuiTypography-root']"));
        titleOfSearchResult = titleElement.getText();
        // System.out.println(titleOfSearchResult);

=======
     * Return title of the parentElement denoting the card content section of a
     * search result
     */
    public String getTitleofResult() {
        String titleOfSearchResult = "";
>>>>>>> theirs
        return titleOfSearchResult;
    }

    /*
     * Return Boolean denoting if the open size chart operation was successful
     */
    public Boolean openSizechart() {
        try {

            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 04: MILESTONE 2
            // Find the link of size chart in the parentElement and click on it
            parentElement
                    .findElement(By.xpath("//button[contains(normalize-space(),'Size chart')]"))
                    .click();
                    
            return true;
        } catch (Exception e) {
            System.out.println("Exception while opening Size chart: " + e.getMessage());
            return false;
        }
    }

    /*
     * Return Boolean denoting if the close size chart operation was successful
     */
    public Boolean closeSizeChart(WebDriver driver) {
        try {
            Thread.sleep(2000);
            Actions action = new Actions(driver);

            // Clicking on "ESC" key closes the size chart modal
            action.sendKeys(Keys.ESCAPE);
            action.perform();
            Thread.sleep(2000);
            return true;
        } catch (Exception e) {
            System.out.println("Exception while closing the size chart: " + e.getMessage());
            return false;
        }
    }

    /*
     * Return Boolean based on if the size chart exists
     */
    public Boolean verifySizeChartExists() {
        Boolean status = false;
        try {
<<<<<<< ours
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 04: MILESTONE 2
            /*
             * Check if the size chart element exists. If it exists, check if the text of the
             * element is "SIZE CHART". If the text "SIZE CHART" matches for the element, set status
             * = true , else set to false
             */
            WebElement sizeButton = parentElement
                    .findElement(By.xpath("//button[contains(normalize-space(),'Size chart')]"));
            if (sizeButton.isDisplayed()) {
                if (sizeButton.getText().equalsIgnoreCase("SIZE CHART")) {
                    status = true;
                }
            }
=======
            /*
             * Check if the size chart element exists. If it exists, check if the text of
             * the element is "SIZE CHART". If the text "SIZE CHART" matches for the
             * element, set status = true , else set to false
             */
>>>>>>> theirs
            return status;
        } catch (Exception e) {
            return status;
        }
    }

    /*
<<<<<<< ours
     * Return Boolean if the table headers and body of the size chart matches the expected values
     */
    public Boolean validateSizeChartContents(List<String> expectedTableHeaders,
            List<List<String>> expectedTableBody, WebDriver driver) {
        Boolean status = false;
        try {
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 04: MILESTONE 2
            /*
             * Locate the table element when the size chart modal is open
             * 
             * Validate that the contents of expectedTableHeaders is present as the table header in
             * the same order
             * 
             * Validate that the contents of expectedTableBody are present in the table body in the
             * same order
             */
            WebDriverWait expliciWait = new WebDriverWait(driver, 5);

            WebElement table = driver.findElement(By.cssSelector(".MuiTable-root"));
            List<WebElement> tableHeaders = expliciWait.until(ExpectedConditions
                    .visibilityOfAllElements(table.findElements(By.tagName("th"))));
            boolean flag = false;
            if (tableHeaders.size() == expectedTableHeaders.size()) {
                for (int i = 0; i < tableHeaders.size(); i++) {
                    if (tableHeaders.get(i).getText().contains(expectedTableHeaders.get(i))) {
                        flag = true;
                    } else {
                        flag = false;
                        break;
                    }
                }
                List<WebElement> rows = table.findElements(By.xpath("//tbody/tr"));

                if (rows.size() == expectedTableBody.size()) {
                    for (int r = 0; r < expectedTableBody.size(); r++) {
                        List<WebElement> cells = rows.get(r).findElements(By.xpath("./td"));
                        for (int td = 0; td < expectedTableBody.get(r).size(); td++) {
                            if (cells.get(td).getText()
                                    .contains(expectedTableBody.get(r).get(td))) {
                                flag = true;
                            } else {
                                flag = false;
                            }

                        }
                    }
                }
                status = flag;
            }

=======
     * Return Boolean if the table headers and body of the size chart matches the
     * expected values
     */
    public Boolean validateSizeChartContents(List<String> expectedTableHeaders, List<List<String>> expectedTableBody,
            WebDriver driver) {
        Boolean status = true;
        try {
            /*
             * Locate the table element when the size chart modal is open
             * 
             * Validate that the contents of expectedTableHeaders is present as the table
             * header in the same order
             * 
             * Validate that the contents of expectedTableBody are present in the table body
             * in the same order
             */
>>>>>>> theirs
            return status;

        } catch (Exception e) {
            System.out.println("Error while validating chart contents");
            return false;
        }
    }

    /*
     * Return Boolean based on if the Size drop down exists
     */
    public Boolean verifyExistenceofSizeDropdown(WebDriver driver) {
        Boolean status = false;
        try {
            // TODO: CRIO_TASK_MODULE_TEST_AUTOMATION - TEST CASE 04: MILESTONE 2
            // If the size dropdown exists and is displayed return true, else return false
            status = driver.findElement(By.id("uncontrolled-native")).isDisplayed();
            return status;
        } catch (Exception e) {
            return status;
        }
    }
<<<<<<< ours
}
=======
}
>>>>>>> theirs
