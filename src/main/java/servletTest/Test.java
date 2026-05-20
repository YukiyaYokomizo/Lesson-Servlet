package servletTest;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import tool.Page;

/**
 * Servlet implementation class ServletTest
 */
@WebServlet("/servletTest/Test")
public class Test extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html; UTF-8");
		PrintWriter out = response.getWriter();
		
		request.setCharacterEncoding("UTF-8");
		String name = request.getParameter("name");
		String company = request.getParameter("company");
		String mail = request.getParameter("e-mail");
		String contents = request.getParameter("contents");
		String[] magazine = request.getParameterValues("genre");
		String[] siryou = request.getParameterValues("資料");
		
		Page.header(out);
		
		out.println("<p>氏名：" + name + "</p>");
		out.println("<p>会社名：" + company + "</p>");
		out.println("<p>メールアドレス：" + mail + "</p>");
		out.println("<p>お問い合わせ内容：" + contents + "</p>");
		
		if(magazine != null) {
			out.println("<p>登録したメルマガ：</p>");
			for(String item : magazine) {
				out.println("<p>" + item + "</p>");
			}
		}else {
			out.print("<p>登録したメルマガなし</p>");
		}
		
		if( siryou[0].equals("Yes")) {
			out.println("<p>この度は資料請求していただきありがとうございます。以下のリンクよりダウンロード可能です。</p>");
			out.println("<p>URL</p>");
		}
		if( siryou[0].equals("No")) {
			out.println("<p>資料請求なし</p>");
		}
		
		Page.footer(out);
	}
}

//もうあまりできることがないので感想とか。できなかったこととか。
//やりたかったけどできなかったこと：
//テスト１のところで、図を描きたかったけど、Excelでやる方法がわからなかった。
//クライアント⇒コントローラー⇔モデル⇔DB
//        ⇖   ⇓
//　　　　　　　　ビュー
//順番は、
//クライアント→コントローラー→モデル→DB→モデル→コントローラー→ビュー→クライアント
//ですね。多分。
//        
//テスト３はたくさんある。必須項目(名前とか)を必須にする方法がわからなかった。
//ファイルの指定(action="")のところが全然わからなかった。一応つながる（？）状態にはなったけど、正しくなさそう。
//１９行目、なぜかdoPostでできなかった。なぜかdoGetなら動いた。しょうがないのでdoGetで提出。
//Page.header(out), Page.footer(out)の間をjspに任せるべきかどうかもわからなかったし、やり方もわからなかった。
//表示するところだからビューかな？と思ったり、でも業務的な処理だからモデルかな？とも思ったり。
//forwardとか使うのかな？と思いつつもコードの書き方がわからず。






