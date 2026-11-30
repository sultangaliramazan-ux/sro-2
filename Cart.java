package kz.edu.cart;

import jakarta.servlet.http.HttpSession;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/** Себет. HttpSession ішінде "cart" атрибуты ретінде сақталады. */
public class Cart implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final String ATTR = "cart";

    private Map<Integer, CartItem> items = new LinkedHashMap<>();

    /** Сессиядан себетті алады, жоқ болса жаңасын жасап, сессияға салады. */
    public static Cart from(HttpSession session) {
        Cart cart = (Cart) session.getAttribute(ATTR);
        if (cart == null) {
            cart = new Cart();
            session.setAttribute(ATTR, cart);
        }
        return cart;
    }

    public void add(Product p) {
        CartItem item = items.get(p.getId());
        if (item == null) {
            items.put(p.getId(), new CartItem(p.getId(), p.getName(), p.getPrice(), 1));
        } else {
            item.setQuantity(item.getQuantity() + 1);
        }
    }

    public void changeQuantity(int productId, int delta) {
        CartItem item = items.get(productId);
        if (item == null) return;
        int q = item.getQuantity() + delta;
        if (q <= 0) {
            items.remove(productId);
        } else {
            item.setQuantity(q);
        }
    }

    public void remove(int productId) { items.remove(productId); }

    public void clear() { items.clear(); }

    public Collection<CartItem> getItems() { return new ArrayList<>(items.values()); }

    public int getTotalQuantity() {
        int n = 0;
        for (CartItem i : items.values()) n += i.getQuantity();
        return n;
    }

    public long getTotal() {
        long sum = 0;
        for (CartItem i : items.values()) sum += i.getSubtotal();
        return sum;
    }

    public boolean isEmpty() { return items.isEmpty(); }
}
