import Pages.LoginPage;
import Pages.ShoppingCartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ShoppingCartTest extends BaseTest {

    private static final String STANDARD_USER = "standard_user";
    private static final String PROBLEM_USER = "problem_user";
    private static final String PASSWORD = "secret_sauce";

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";
    private static final String FLEECE_JACKET = "Sauce Labs Fleece Jacket";

    private ShoppingCartPage loginAndOpenCartPage() {
        new LoginPage(driver).login(STANDARD_USER, PASSWORD);
        return new ShoppingCartPage(driver);
    }

    // TC_CART_001: Verify adding a product to the cart from inventory page
    @Test
    public void tcCart001_verifyAddingProductFromInventoryPage() {
        ShoppingCartPage cartPage = loginAndOpenCartPage();

        cartPage.addProductFromInventory(BACKPACK);

        Assert.assertEquals(cartPage.getActionButtonText(BACKPACK), "Remove",
                "Button text should change to 'Remove' after adding item.");
        Assert.assertEquals(cartPage.getCartBadgeCount(), "1",
                "Cart badge should update to '1'.");
    }

    // TC_CART_002: Verify adding multiple products to the cart
    @Test
    public void tcCart002_verifyAddingMultipleProductsToCart() {
        ShoppingCartPage cartPage = loginAndOpenCartPage();

        cartPage.addProductFromInventory(BACKPACK);
        cartPage.addProductFromInventory(BIKE_LIGHT);

        Assert.assertEquals(cartPage.getCartBadgeCount(), "2",
                "Cart badge should show '2'.");

        cartPage.openCartPage();
        List<String> itemsInCart = cartPage.getCartItemNames();
        Assert.assertTrue(itemsInCart.contains(BACKPACK), "Backpack should appear in Cart page.");
        Assert.assertTrue(itemsInCart.contains(BIKE_LIGHT), "Bike Light should appear in Cart page.");
        Assert.assertEquals(itemsInCart.size(), 2, "Cart should contain both added items.");
    }

    // TC_CART_003: Verify removing a product from Inventory page
    @Test
    public void tcCart003_verifyRemovingProductFromInventoryPage() {
        ShoppingCartPage cartPage = loginAndOpenCartPage();

        cartPage.addProductFromInventory(BACKPACK);
        Assert.assertEquals(cartPage.getCartBadgeCount(), "1");

        cartPage.removeProductFromInventory(BACKPACK);

        Assert.assertEquals(cartPage.getActionButtonText(BACKPACK), "Add to cart",
                "Button text should revert to 'Add to cart'.");
        Assert.assertFalse(cartPage.isCartBadgeDisplayed(),
                "Cart badge should disappear when cart becomes empty.");
    }

    // TC_CART_004: Verify removing a product from inside Cart page
    @Test
    public void tcCart004_verifyRemovingProductFromInsideCartPage() {
        ShoppingCartPage cartPage = loginAndOpenCartPage();

        cartPage.addProductFromInventory(BACKPACK);
        cartPage.openCartPage();
        cartPage.removeProductFromCartPage(BACKPACK);

        Assert.assertEquals(cartPage.getCartItemsCount(), 0,
                "Item should disappear from cart list.");
        Assert.assertFalse(cartPage.isCartBadgeDisplayed(),
                "Cart badge should disappear when item is removed.");
    }

    // TC_CART_005: Verify persistence of cart items on page refresh
    @Test
    public void tcCart005_verifyPersistenceOfCartItemsOnPageRefresh() {
        ShoppingCartPage cartPage = loginAndOpenCartPage();

        cartPage.addProductFromInventory(BACKPACK);
        cartPage.addProductFromInventory(BIKE_LIGHT);
        cartPage.refreshPage();

        Assert.assertEquals(cartPage.getCartBadgeCount(), "2",
                "Cart badge count should remain '2' after refresh.");

        cartPage.openCartPage();
        List<String> itemsInCart = cartPage.getCartItemNames();
        Assert.assertTrue(itemsInCart.contains(BACKPACK), "Backpack should persist after refresh.");
        Assert.assertTrue(itemsInCart.contains(BIKE_LIGHT), "Bike Light should persist after refresh.");
    }

    // TC_CART_006: Verify 'Continue Shopping' button functionality
    @Test
    public void tcCart006_verifyContinueShoppingButtonFunctionality() {
        ShoppingCartPage cartPage = loginAndOpenCartPage();

        cartPage.openCartPage();
        cartPage.clickContinueShopping();

        Assert.assertTrue(cartPage.getCurrentUrl().contains("inventory.html"),
                "Should navigate back to inventory page.");
    }

    // TC_CART_007: Verify cart behavior with problem_user (Known defect: BUG_CART_001)
    @Test
    public void tcCart007_verifyCartBehaviorWithProblemUser() {
        new LoginPage(driver).login(PROBLEM_USER, PASSWORD);
        ShoppingCartPage cartPage = new ShoppingCartPage(driver);

        cartPage.addProductFromInventory(BACKPACK);
        Assert.assertEquals(cartPage.getCartBadgeCount(), "1");

        cartPage.removeProductFromInventory(BACKPACK);

        Assert.assertFalse(cartPage.isCartBadgeDisplayed(),
                "Expected item to be removed smoothly (fails on problem_user due to BUG_CART_001).");
        Assert.assertTrue(cartPage.isAddToCartButtonDisplayed(BACKPACK),
                "Expected 'Add to cart' button to reappear after removal.");
    }

    // TC_CART_008: Verify adding item from Product Details page
    @Test
    public void tcCart008_verifyAddingItemFromProductDetailsPage() {
        ShoppingCartPage cartPage = loginAndOpenCartPage();

        cartPage.openProductDetails(FLEECE_JACKET);
        cartPage.addProductFromDetailsPage();

        Assert.assertEquals(cartPage.getCartBadgeCount(), "1",
                "Cart badge should increment to '1' when added from details page.");
    }
}
