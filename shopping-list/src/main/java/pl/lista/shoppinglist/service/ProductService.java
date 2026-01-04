package pl.lista.shoppinglist.service;

import org.springframework.stereotype.Service;
import pl.lista.shoppinglist.model.Product;
import pl.lista.shoppinglist.model.ShoppingList;
import pl.lista.shoppinglist.repository.ProductRepository;
import pl.lista.shoppinglist.repository.ShoppingListRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final ShoppingListRepository shoppingListRepository;

    public ProductService(ProductRepository productRepository,
                          ShoppingListRepository shoppingListRepository) {
        this.productRepository = productRepository;
        this.shoppingListRepository = shoppingListRepository;
    }

    /**
     * Dodaje produkt do listy zakupów
     */
    public Product addProductToList(Long listId, Product product) {
        ShoppingList list = shoppingListRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException(
                        "Lista o ID " + listId + " nie istnieje"));

        product.setPurchased(false);
        product.setShoppingList(list);

        return productRepository.save(product);
    }

    /**
     * Zwraca wszystkie produkty
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Oznacza produkt jako kupiony
     */
    public Product markProductAsPurchased(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException(
                        "Produkt o ID " + productId + " nie istnieje"));

        product.setPurchased(true);
        return productRepository.save(product);
    }

    /**
     * Usuwa produkt
     */
    public void deleteProduct(Long productId) {
        if (!productRepository.existsById(productId)) {
            throw new RuntimeException(
                    "Produkt o ID " + productId + " nie istnieje");
        }
        productRepository.deleteById(productId);
    }
}

