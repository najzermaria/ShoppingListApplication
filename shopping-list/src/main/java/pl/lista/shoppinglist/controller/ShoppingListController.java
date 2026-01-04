package pl.lista.shoppinglist.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import pl.lista.shoppinglist.model.ShoppingList;
import pl.lista.shoppinglist.service.ShoppingListService;

@RestController
@RequestMapping("/api/lists")
public class ShoppingListController {

    private final ShoppingListService service;

    public ShoppingListController(ShoppingListService service) {
        this.service = service;
    }

    // GET /api/lists
    @GetMapping
    public List<ShoppingList> getAllLists() {
        return service.getAllLists();
    }

    // POST /api/lists
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShoppingList createList(@RequestBody ShoppingList list) {
        return service.createList(list);
    }
}
