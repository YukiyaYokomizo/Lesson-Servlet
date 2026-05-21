package chapter14;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import tool.Page;

/**
 * Servlet implementation class Select
 */
@WebServlet("/chapter14/select")
public class Select extends HttpServlet {
		public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			response.setContentType("text/html; charset=UTF-8");
			PrintWriter out = response.getWriter();
			
			request.setCharacterEncoding("UTF-8");
			String count = request.getParameter("count");
			String payment = request.getParameter("payment");
			String review = request.getParameter("review");
			String mail = request.getParameter("mail");
			
			int quantity = Integer.parseInt(count);
			boolean recieveMail = mail != null;
			
			try {
				InitialContext ic = new InitialContext();
				DataSource ds = (DataSource) ic.lookup("java:/comp/env/jdbc/book");
				Connection con = ds.getConnection();
				
					PreparedStatement st = con.prepareStatement("insert into purchase (quantity, payment, review, mail) values(?, ?, ?, ?)");
					st.setInt(1, quantity);
					st.setString(2, payment);
					st.setString(3, review);
					st.setBoolean(4, recieveMail);
					
					st.executeUpdate();
//				st.close();
				con.close();
			} catch (Exception e) {
				e.printStackTrace(out);
			}
			
			
			
			
			
			Page.header(out);
			
			out.print("<p>" + count + "個の商品をカートに入れました。</p>");
			out.print("<p>お支払方法を" + payment + "に設定しました。</p>");
			out.print("<p>ご感想ありがとうございます。</p>");
			out.print("<p>「" + review + "」</p>");
			
			if(mail != null) {
				out.print("<p>メールをお送りします。</p>");
			}else {
				out.print("<p>メールはお送りしません。</p>");
			}
			
			Page.footer(out);
		}

}