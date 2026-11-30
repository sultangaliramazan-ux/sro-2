package kz.edu.cart;

import java.io.Serializable;

/** Себеттегі бір жол. Serializable — сессия Redis-ке жазылу үшін міндетті. */
public class CartItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private int productId;
    private String name;
    private int price;
    private int quantity;

    public CartItem() { }

    public CartItem(int productId, String name, int price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public long getSubtotal() { return (long) price * quantity; }
}
