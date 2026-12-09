package Pages;

import Utilities.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCartPage {

    private final Utility utility;

    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartItems = By.className("cart_item");
    private final By cartItemNames = By.cssSelector(".cart_item .inventory_item_name");
    private final By continueShoppingButton = By.id("continue-shopping");
    private final By detailsAddToCartButton = By.id("add-to-cart");

    public ShoppingCartPage(WebDriver driver) {
        this.utility = new Utility(driver);
    }

    private String toSlug(String productName) {
        return productName.toLowerCase().trim().replaceAll("[^a-z0-9]+", "-");
    }

    private By addToCartButtonByProduct(String productName) {
        return By.cssSelector("[data-test='add-to-cart-" + toSlug(productName) + "']");
    }

    private By removeButtonByProduct(String productName) {
        return By.cssSelector("[data-test='remove-" + toSlug(productName) + "']");
    }

    private By productTitleLink(String productName) {
        return By.xpath("//*[contains(@class,'inventory_item_name') and normalize-space()='" + productName + "']");
    }

    public void addProductFromInventory(String productName) {
        utility.click(addToCartButtonByProduct(productName));
    }

    public void removeProductFromInventory(String productName) {
        utility.click(removeButtonByProduct(productName));
    }

    public String getActionButtonText(String productName) {
        By removeBtn = removeButtonByProduct(productName);
        if (utility.isElementDisplayed(removeBtn)) {
            return utility.getText(removeBtn);
        }
        return utility.getText(addToCartButtonByProduct(productName));
    }

    public boolean isAddToCartButtonDisplayed(String productName) {
        return utility.isElementDisplayed(addToCartButtonByProduct(productName));
    }

    public String getCartBadgeCount() {
        return utility.getText(cartBadge);
    }

    public boolean isCartBadgeDisplayed() {
        return utility.isElementDisplayed(cartBadge);
    }

    public void openCartPage() {
        utility.click(cartLink);
    }

    public void removeProductFromCartPage(String productName) {
        utility.click(removeButtonByProduct(productName));
    }

    public List<String> getCartItemNames() {
        List<WebElement> elements = utility.getElements(cartItemNames);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText().trim());
        }
        return names;
    }

    public int getCartItemsCount() {
        return utility.getElements(cartItems).size();
    }

    public void clickContinueShopping() {
        utility.click(continueShoppingButton);
    }

    public void openProductDetails(String productName) {
        utility.click(productTitleLink(productName));
    }

    public void addProductFromDetailsPage() {
        utility.click(detailsAddToCartButton);
    }

    public void refreshPage() {
        utility.refreshPage();
    }

    public String getCurrentUrl() {
        return utility.getCurrentUrl();
    }
}
