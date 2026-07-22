package eStore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static eStore.ProductCategory.ELECTRONICS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.AssertionsKt.assertNotNull;


class UserTest {

    Customer user;

    @BeforeEach
    void setUp(){
        user = new Customer(
                "Kayode",
                "Asemudara",
                "kay@hello.com",
                "Semicolon village",
                "jankari",
                20,
                "0815317462"
        );
    }

    @Test
    public void testCreateRandomUser() {
        assertNotNull(user);
        assertEquals("Kayode Asemudara", user.getName());
        assertEquals("kay@hello.com", user.getEmail());
    }

    @Test
    public void testCreateProduct(){
        Product product = new Product(
                "NINSWITCH005",
                "Nintendo-Switch",
                5000,
                "A handheld gaming consoles that is pocket and travel friendly",
                ELECTRONICS
        );
        assertNotNull(product);
        assertEquals("Nintendo-Switch", product.getProductName());
    }

    @Test
    public void testAddItemToShoppingCart(){
        ShoppingCart myCart = new ShoppingCart();
        Product acoustic = new Product("SMG-500", "Smiger-LG", 95000, "A beautiful and best sunding semi-acoustic guitar", ELECTRONICS);
        Product bass = new Product("SMG-1000", "Smiger-Bass", 95000, "A beautiful and best sunding bass guitar", ELECTRONICS);
        Item acoustics = new Item("acoustic", 1);
        Item acousticBass = new Item("acoustic", 1);
        myCart.addItem(acoustics);
        myCart.addItem(acousticBass);
        assertNotNull(myCart);
        assertEquals(2, myCart.getItems().size());
    }

    @Test
    public void testAddItemAndSeeItemInCart() {
        ShoppingCart myCart = new ShoppingCart();
        Item acoustic = new Item("acoustic", 1);
        Item powerBrick = new Item("Oraimo-power-station", 2);
        myCart.addItem(acoustic);
        myCart.addItem(powerBrick);
        assertEquals(2, myCart.getItems().size());
        assertEquals(acoustic, myCart.getItems().getFirst());
        System.out.println(myCart.getItems().getFirst().getItemName());
        assertEquals(powerBrick, myCart.getItems().getLast());
        System.out.println(myCart.getItems().getLast().getItemName());
    }
}
