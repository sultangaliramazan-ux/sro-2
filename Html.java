package kz.edu.cart;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.net.InetAddress;

/** HTML беттің ортақ каркасы және көмекші әдістер. */
final class Html {
    private Html() {}

    static String esc(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }

    /** Қай түйін жауап бергенін көрсету үшін (кластер демонстрациясы). */
    static String node() {
        String n = System.getenv("NODE_NAME");
        if (n != null && !n.isBlank()) return n;
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            return "local";
        }
    }

    static String money(long v) {
        return String.format("%,d ₸", v).replace(',', ' ');
    }

    static String page(HttpServletRequest req, String title, String body) {
        HttpSession session = req.getSession();
        Cart cart = Cart.from(session);
        String ctx = req.getContextPath();

        StringBuilder sb = new StringBuilder();
        sb.append("<!doctype html><html lang=\"kk\"><head><meta charset=\"UTF-8\">")
          .append("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">")
          .append("<title>").append(esc(title)).append("</title>")
          .append("<style>")
          .append("body{font-family:system-ui,sans-serif;max-width:760px;margin:0 auto;padding:16px;color:#222}")
          .append("nav a{margin-right:16px}")
          .append(".status{background:#eef3ff;border:1px solid #c5d3ff;border-radius:8px;padding:10px 14px;margin:12px 0;font-size:14px}")
          .append(".status code{background:#fff;padding:1px 5px;border-radius:4px}")
          .append("table{border-collapse:collapse;width:100%}")
          .append("td,th{border-bottom:1px solid #ddd;padding:8px;text-align:left}")
          .append("button{padding:4px 10px;cursor:pointer}")
          .append("form{display:inline}")
          .append("</style></head><body>")
          .append("<h1>").append(esc(title)).append("</h1>")
          .append("<nav><a href=\"").append(ctx).append("/\">Каталог</a>")
          .append("<a href=\"").append(ctx).append("/cart\">Себет (")
          .append(cart.getTotalQuantity()).append(")</a></nav>")
          .append("<div class=\"status\">Жауап берген түйін: <b>").append(esc(node()))
          .append("</b><br>Сессия ID: <code>").append(esc(session.getId()))
          .append("</code></div>")
          .append(body)
          .append("</body></html>");
        return sb.toString();
    }
}
