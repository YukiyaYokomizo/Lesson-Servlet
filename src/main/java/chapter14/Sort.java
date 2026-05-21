package chapter14;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import tool.Page;

/**
 * Servlet implementation class AscendingSort
 */
@WebServlet("/chapter14/sort")
public class Sort extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter out = response.getWriter();
		Page.header(out);
		try {
			InitialContext ic = new InitialContext();
			DataSource ds = (DataSource) ic.lookup("java:/comp/env/jdbc/book");
			Connection con = ds.getConnection();
			
			request.setCharacterEncoding("UTF-8");
			String sort = request.getParameter("sort");
			
			if(sort.equals("昇順")) {
				PreparedStatement st = con.prepareStatement("select * from product order by price");
				ResultSet rs = st.executeQuery();

				while (rs.next()) {
					out.print(rs.getInt("id"));
					out.print(":");
					out.print(rs.getString("name"));
					out.print(":");
					out.print(rs.getInt("price") + "円");
					out.print("<br>");
				}
			}else {
				PreparedStatement st = con.prepareStatement("select * from product order by price desc");
				ResultSet rs = st.executeQuery();

				while (rs.next()) {
					out.print(rs.getInt("id"));
					out.print(":");
					out.print(rs.getString("name"));
					out.print(":");
					out.print(rs.getInt("price") + "円");
					out.print("<br>");
				}

			}
			
			
//			st.close();
			con.close();
		} catch (Exception e) {
			e.printStackTrace(out);
		}
		Page.footer(out);

	}

}
