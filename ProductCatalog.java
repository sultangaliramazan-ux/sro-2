package kz.edu.cart;

import java.util.List;
import java.util.Optional;

/** Қарапайым статикалық каталог (дерекқорсыз). */
public final class ProductCatalog {
    private static final List<Product> PRODUCTS = List.of(
            new Product(1, "Ноутбук", 450_000),
            new Product(2, "Монитор", 120_000),
            new Product(3, "Пернетақта", 25_000),
            new Product(4, "Тышқан", 12_000),
            new Product(5, "Құлаққап", 30_000)
    );

    private ProductCatalog() {}

    public static List<Product> all() { return PRODUCTS; }

    public static Optional<Product> find(int id) {
        return PRODUCTS.stream().filter(p -> p.getId() == id).findFirst();
    }
}
