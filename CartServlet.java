package kz.edu.cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * GET  /cart — себетті көрсету.
 * POST /cart — әрекет: add | inc | dec | remove | clear (кейін redirect, PRG үлгісі).
 */
@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String ctx = req.getContextPath();
        Cart cart = Cart.from(req.getSession());

        StringBuilder body = new StringBuilder();
        if (cart.isEmpty()) {
            body.append("<p>Себет бос.</p>");
        } else {
            body.append("<table><tr><th>Тауар</th><th>Бағасы</th><th>Саны</th><th>Сома</th><th></th></tr>");
            for (CartItem i : cart.getItems()) {
                body.append("<tr><td>").append(Html.esc(i.getName())).append("</td>")
                    .append("<td>").append(Html.money(i.getPrice())).append("</td>")
                    .append("<td>")
                    .append(button(ctx, "dec", i.getProductId(), "−"))
                    .append(" ").append(i.getQuantity()).append(" ")
                    .append(button(ctx, "inc", i.getProductId(), "+"))
                    .append("</td>")
                    .append("<td>").append(Html.money(i.getSubtotal())).append("</td>")
                    .append("<td>").append(button(ctx, "remove", i.getProductId(), "Жою"))
                    .append("</td></tr>");
            }
            body.append("<tr><td colspan=\"3\"><b>Барлығы</b></td><td colspan=\"2\"><b>")
                .append(Html.money(cart.getTotal())).append("</b></td></tr></table>")
                .append("<p>").append(button(ctx, "clear", 0, "Себетті тазалау")).append("</p>");
        }

        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write(Html.page(req, "Себет", body.toString()));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();
        Cart cart = Cart.from(session);

        String action = req.getParameter("action");
        int id = parseId(req.getParameter("id"));

        if (action != null) {
            switch (action) {
                case "add" -> ProductCatalog.find(id).ifPresent(cart::add);
                case "inc" -> cart.changeQuantity(id, +1);
                case "dec" -> cart.changeQuantity(id, -1);
                case "remove" -> cart.remove(id);
                case "clear" -> cart.clear();
                default -> { }
            }
        }

        // МАҢЫЗДЫ: өзгертілген объектіні сессияға қайта жазамыз.
        // Сонда сессия менеджері (Redis) өзгерісті сөзсіз байқайды.
        session.setAttribute(Cart.ATTR, cart);

        resp.sendRedirect(req.getContextPath() + "/cart");
    }

    private static int parseId(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static String button(String ctx, String action, int id, String label) {
        return "<form method=\"post\" action=\"" + ctx + "/cart\">"
                + "<input type=\"hidden\" name=\"action\" value=\"" + action + "\">"
                + "<input type=\"hidden\" name=\"id\" value=\"" + id + "\">"
                + "<button type=\"submit\">" + label + "</button></form>";
    }
}
