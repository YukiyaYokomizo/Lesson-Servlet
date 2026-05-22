package chapter15;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import bean.Product;
import dao.ProductDAO;
import tool.Page;

@WebServlet("/chapter15/sort")
public class Sort extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");

        PrintWriter out = response.getWriter();

        Page.header(out);

        try {

            request.setCharacterEncoding("UTF-8");

            String sort = request.getParameter("sort");

            ProductDAO dao = new ProductDAO();

            List<Product> list;

            if (sort.equals("昇順")) {

                list = dao.ascend();

            } else {

                list = dao.descend();
            }

            // 表示
            for (Product p : list) {

                out.println(p.getId() + " : "
                        + p.getName() + " : "
                        + p.getPrice() + "<br>");
            }

        } catch (Exception e) {

            e.printStackTrace(out);
        }

        Page.footer(out);
    }
}