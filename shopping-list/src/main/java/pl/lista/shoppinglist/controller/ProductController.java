package pl.lista.shoppinglist.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import pl.lista.shoppinglist.model.Product;
import pl.lista.shoppinglist.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET /api/products
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // POST /api/products/list/{listId}
    @PostMapping("/list/{listId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProductToList(@PathVariable Long listId,
                                    @RequestBody Product product) {
        return service.addProductToList(listId, product);
    }

    // PUT /api/products/{id}/buy
    @PutMapping("/{id}/buy")
    public Product markAsPurchased(@PathVariable Long id) {
        return service.markProductAsPurchased(id);
    }

    // DELETE /api/products/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }
}
