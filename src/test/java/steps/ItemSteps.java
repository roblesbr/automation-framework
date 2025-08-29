package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.ItemPage;
import utils.WebDriverManager;

import static org.testng.AssertJUnit.*;

public class ItemSteps {

    private WebDriver driver = WebDriverManager.getDriver();
    private ItemPage itemPage = new ItemPage(driver);
    private String createdItemText = "";

    private String imagePath = "/Users/roblesbr/Documents/selenium/src/main/resources/coleman.jpg";
    private int bannersBefore = 0;
    private int expectedDelta = 1;

    @Given("I am on the items page")
    public void iAmOnItemsPage() {
        driver.get("http://immense-hollows-74271.herokuapp.com/");
        bannersBefore = itemPage.getBannerCount();
        expectedDelta = 0;
    }

    @When("I create a new item with name {string} and description {string}")
    public void iCreateNewItem(String name, String desc) {
        createdItemText = name;
        expectedDelta = 1;
        itemPage.createItem(name + " " + desc);
    }

    @When("I create a new item with the text {string} and image {string}")
    public void iCreateNewItemWithImage(String name, String imagePath){
        createdItemText = name;
        expectedDelta = 1;
        itemPage.uploadImage(imagePath);
        itemPage.createItem(name);
    }

    @When("I edit the item {string} to have name {string} and description {string}")
    public void editItem(String oldName, String newName, String newDesc) {
        createdItemText = newName + " " + newDesc;
        expectedDelta = 0;
        itemPage.editItem(oldName, createdItemText);
    }

    @When("I edit the item with the text {string} to {string}")
    public void editItemByText(String oldText, String newText) {
        createdItemText = newText;
        expectedDelta = 0;
        itemPage.editItem(oldText, newText);
    }

    @Then("the item with the text {string} should appear in the list")
    public void itemShouldAppear(String expectedText) {
        int after = itemPage.getBannerCount();
        assertEquals(
                "La cantidad de items no coincide con el cambio esperado",
                bannersBefore + expectedDelta,
                after
        );
        assertTrue("No se encontró el texto esperado en la lista",
                itemPage.isItemTextPresentInList(expectedText));
        bannersBefore = after;
    }

    // 🔹 DELETE — solo cambié las anotaciones y nombres de método para que casen con el feature
    @When("I delete the item with the text {string}")
    public void deleteItemWithText(String name) {
        expectedDelta = -1;
        itemPage.deleteItem(name);   // Usás la implementación que busca y borra por texto
    }

    @Then("the item with the text {string} should not appear in the list")
    public void itemWithTextShouldNotAppear(String name) {
        int after = itemPage.getBannerCount();
        assertEquals(
                "La cantidad de items no coincide con el cambio esperado",
                bannersBefore + expectedDelta,
                after
        );
        assertFalse("El ítem no aparece en la lista",
                itemPage.isItemTextPresentInList(name));
        bannersBefore = after;
    }

    // 🔹 MAX LENGTH
    @When("I try to create an item with description longer than 255 characters")
    public void createItemWithLongDesc() {
        String longDesc = "x".repeat(300);
        createdItemText = longDesc;
        expectedDelta = 0;
        itemPage.uploadImage(imagePath);
        itemPage.createItem(longDesc);
    }

    @Then("I should see a validation error")
    public void validationError() {
        assertTrue("No se mostró el mensaje de validación",
                itemPage.isValidationErrorDisplayed());
    }

    // 🔹 CREATORS
    @Then("the item {string} should appear in the list")
    public void creatorsShouldAppear(String expectedText) {
        assertTrue("No se encontró el texto esperado en la lista",
                itemPage.isItemTextPresentInList(expectedText));
    }
}
