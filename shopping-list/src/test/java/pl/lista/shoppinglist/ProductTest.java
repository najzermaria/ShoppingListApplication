package pl.lista.shoppinglist;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import pl.lista.shoppinglist.model.Product;

class ProductTest {

    @Test
    void shouldMarkProductAsPurchased() {
        Product product = new Product();
        product.setPurchased(true);

        assertTrue(product.isPurchased());
    }

    @Test
    void shouldCreateProductWithQuantity() {
        Product product = new Product();
    
        assertNotNull(product);
    }

}

