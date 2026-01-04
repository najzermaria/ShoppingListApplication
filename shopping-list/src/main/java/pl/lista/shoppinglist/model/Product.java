package pl.lista.shoppinglist.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int quantity;

    private boolean purchased = false;

    @ManyToOne
    @JoinColumn(name = "shopping_list_id")
    @JsonIgnore
    private ShoppingList shoppingList;


    public Product() {
    }

    public Product(String name, int quantity, ShoppingList shoppingList) {
        this.name = name;
        this.quantity = quantity;
        this.shoppingList = shoppingList;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isPurchased() {
        return purchased;
    }

    public ShoppingList getShoppingList() {
        return shoppingList;
    }

    // 🔴 TEN SETTER JEST KLUCZOWY
    public void setShoppingList(ShoppingList shoppingList) {
        this.shoppingList = shoppingList;
    }

    public void setPurchased(boolean purchased) {
        this.purchased = purchased;
    }
}
