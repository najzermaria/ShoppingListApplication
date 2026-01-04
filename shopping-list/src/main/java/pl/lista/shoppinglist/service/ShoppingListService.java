package pl.lista.shoppinglist.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import pl.lista.shoppinglist.model.ShoppingList;
import pl.lista.shoppinglist.repository.ShoppingListRepository;

@Service
public class ShoppingListService {

    private final ShoppingListRepository repository;

    public ShoppingListService(ShoppingListRepository repository) {
        this.repository = repository;
    }

    /**
     * Pobiera wszystkie listy zakupów
     */
    public List<ShoppingList> getAllLists() {
        return repository.findAll();
    }

    /**
     * Pobiera listę zakupów po ID
     */
    public Optional<ShoppingList> getListById(Long id) {
        return repository.findById(id);
    }

    /**
     * Tworzy nową listę zakupów
     */
    public ShoppingList createList(ShoppingList shoppingList) {
        return repository.save(shoppingList);
    }

    /**
     * Aktualizuje istniejącą listę zakupów
     */
    public ShoppingList updateList(Long id, ShoppingList listDetails) {
        ShoppingList list = repository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Lista o ID " + id + " nie istnieje"));

        if (listDetails.getName() != null) {
            list.setName(listDetails.getName());
        }

        return repository.save(list);
    }

    /**
     * Usuwa listę zakupów
     */
    public void deleteList(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Lista o ID " + id + " nie istnieje");
        }
        repository.deleteById(id);
    }
}
