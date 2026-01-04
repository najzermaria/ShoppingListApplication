package pl.lista.shoppinglist;

import org.junit.jupiter.api.Test;
import pl.lista.shoppinglist.model.ShoppingList;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingListServiceLogicTest {

    @Test
    void shouldCreateShoppingListObject() {
        ShoppingList list = new ShoppingList("Testowa lista");

        assertNotNull(list);
        assertEquals("Testowa lista", list.getName());
    }
}
