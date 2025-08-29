package pages;

import org.openqa.selenium.*;
import java.util.List;

public class ItemPage {
    private WebDriver driver;

    // Localizadores
    private By editBtn   = By.xpath("//li[14]//div[1]//div[1]//div[1]//button[1]");
    private By deleteBtn = By.xpath("//li[14]//div[1]//div[1]//div[1]//button[2]");

    private By yesDeleteItBtn = By.xpath("/html/body/div[4]/div/div/div[3]/button[1]");
    private By chooseFileBtn = By.id("inputImage");
    private By textField = By.name("text");
    private By createItemBtn = By.cssSelector(".btn.pull-right.btn-success");
    private By updateBtn = By.cssSelector(".btn.pull-right.btn-primary");

    public ItemPage(WebDriver driver) {
        this.driver = driver;
    }

    public void createItem(String text) {
        driver.findElement(textField).sendKeys(text);
        driver.findElement(createItemBtn).click();
    }

    public void editItem(String newText) {
        driver.findElement(editBtn).click();
        driver.findElement(textField).clear();
        driver.findElement(textField).sendKeys(newText);
        driver.findElement(updateBtn).click();
    }

    // 🔹 Borrar el ítem que coincida con el texto
    public void deleteItem(String oldText) {
        for (WebElement banner : getBanners()) {
            String text = banner.getText();
            if (text != null && text.contains(oldText)) {
                banner.findElement(deleteBtn).click();
                banner.findElement(yesDeleteItBtn).click();
                break;
            }
        }
    }

    public boolean isValidationErrorDisplayed() {
        return driver.findElements(By.cssSelector(".error-message")).size() > 0;
    }

    public boolean isTextPresent(String text) {
        return driver.getPageSource().contains(text);
    }

    public void uploadImage(String imagePath) {
        driver.findElement(chooseFileBtn).sendKeys(imagePath);
    }

    private List<WebElement> getBanners() {
        return driver.findElements(By.xpath("//div[@class='media-left']"));
    }

    public int getBannerCount() {
        return getBanners().size();
    }

    public boolean isItemTextPresentInList(String expected) {
        for (WebElement banner : getBanners()) {
            String text = banner.getText();
            if (text != null && text.contains(expected)) {
                return true;
            }
        }
        return false;
    }

    public void editItem(String oldText, String newText) {
        for (WebElement banner : getBanners()) {
            String text = banner.getText();
            if (text != null && text.contains(oldText)) {
                banner.findElement(editBtn).click();
                WebElement input = driver.findElement(textField);
                input.clear();
                input.sendKeys(newText);
                driver.findElement(updateBtn).click();
                break;
            }
        }
    }
}
