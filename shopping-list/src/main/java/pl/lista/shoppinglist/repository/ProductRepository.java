package pl.lista.shoppinglist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pl.lista.shoppinglist.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
