package kz.edu.cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/** Тауар каталогы. "Себетке" батырмасы POST /cart жібереді. */
@WebServlet(urlPatterns = {"", "/"})
public class CatalogServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String ctx = req.getContextPath();
        StringBuilder body = new StringBuilder();
        body.append("<table><tr><th>Тауар</th><th>Бағасы</th><th></th></tr>");
        for (Product p : ProductCatalog.all()) {
            body.append("<tr><td>").append(Html.esc(p.getName())).append("</td>")
                .append("<td>").append(Html.money(p.getPrice())).append("</td>")
                .append("<td><form method=\"post\" action=\"").append(ctx).append("/cart\">")
                .append("<input type=\"hidden\" name=\"action\" value=\"add\">")
                .append("<input type=\"hidden\" name=\"id\" value=\"").append(p.getId()).append("\">")
                .append("<button type=\"submit\">Себетке</button></form></td></tr>");
        }
        body.append("</table>");

        resp.setContentType("text/html;charset=UTF-8");
        resp.getWriter().write(Html.page(req, "Тауар каталогы", body.toString()));
    }
}
