package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class CandidatesPage extends BasePage {

    private final By recruitmentMenu = By.linkText("Recruitment");
    private final By allDropdowns = By.cssSelector("div.oxd-select-text");
    private final By dropdownOptions = By.cssSelector("div.oxd-select-dropdown");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By tableRows = By.cssSelector("div.oxd-table-card");
    private final By recordsFoundText = By.xpath("//span[contains(text(),'Records Found')]");
    private final By noRecordsMessage = By.xpath("//span[text()='No Records Found']");
    private final By toastContainer = By.id("oxd-toaster_1");

    public CandidatesPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToCandidates() {
        click(recruitmentMenu);
        wait.until(ExpectedConditions.urlContains("recruitment/viewCandidates"));
    }

    public void selectVacancy(String vacancyName) {
        List<WebElement> dropdowns = driver.findElements(allDropdowns);
        if (dropdowns.size() < 2) {
            throw new RuntimeException("Expected at least 2 dropdowns, found: " + dropdowns.size());
        }
        WebElement vacancyDropdown = dropdowns.get(1);
        wait.until(ExpectedConditions.elementToBeClickable(vacancyDropdown));
        vacancyDropdown.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownOptions));
        List<WebElement> allOptions = driver.findElements(By.xpath("//div[@role='option']"));
        for (WebElement option : allOptions) {
            System.out.println(" - '" + option.getText() + "'");
        }
        By vacancyOption = By.xpath("//div[@role='option'][normalize-space()='" + vacancyName + "']");
        WebElement optionElement = wait.until(ExpectedConditions.elementToBeClickable(vacancyOption));
        optionElement.click();
        wait.until(ExpectedConditions.textToBePresentInElement(vacancyDropdown, vacancyName));
    }

    public void clickSearch() {
        click(searchButton);
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(noRecordsMessage),
                ExpectedConditions.visibilityOfElementLocated(recordsFoundText)
        ));

        if (!isNoRecordsMessageDisplayed()) {
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tableRows, 0));
        }
    }



    public void searchByVacancy(String vacancyName) {
        selectVacancy(vacancyName);
        clickSearch();
    }

    public int getRecordsCount() {
        try {
            String text = getText(recordsFoundText);
            String number = text.replaceAll("[^0-9]", "");
            return Integer.parseInt(number);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int getTableRowsCount() {
        try {
            List<WebElement> rows = findElements(tableRows);
            return rows.size();
        } catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public boolean verifyRecordsCountMatchesRows() {
        int recordsCount = getRecordsCount();
        int rowsCount = getTableRowsCount();
        System.out.println("Records text shows: " + recordsCount + ", Actual rows: " + rowsCount);
        return recordsCount == rowsCount;
    }

    public void verifyAllRowsMatchVacancy(String vacancyName) {
        List<WebElement> rows = findElements(tableRows);
        for (WebElement row : rows) {
            WebElement vacancyCell = row.findElement(By.cssSelector("div.oxd-table-cell:nth-child(2)"));
            String cellText = vacancyCell.getText();
            if (!cellText.contains(vacancyName)) {
                throw new AssertionError("Row doesn't contain vacancy: " + vacancyName + ", found: " + cellText);
            }
        }
    }

    public boolean isNoRecordsMessageDisplayed() {
        return isDisplayed(noRecordsMessage);
    }

    public boolean isToastContaining(String text) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(toastContainer));
            WebElement toast = findElement(toastContainer);
            return toast.getText().contains(text);
        } catch (Exception e) {
            return false;
        }
    }
}