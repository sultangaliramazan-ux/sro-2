package kz.edu.cart;

/** Каталогтағы тауар (өзгермейтін класс). */
public final class Product {
    private final int id;
    private final String name;
    private final int price; // теңгемен

    public Product(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
}
