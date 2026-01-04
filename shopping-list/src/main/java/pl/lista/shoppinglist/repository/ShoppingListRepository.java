package pl.lista.shoppinglist.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import pl.lista.shoppinglist.model.ShoppingList;

public interface ShoppingListRepository extends JpaRepository<ShoppingList, Long> {
}
