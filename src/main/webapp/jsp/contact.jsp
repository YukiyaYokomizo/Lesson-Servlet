<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<form action="../servletTest/Test" mathod="post">
<p>氏名<input type="text" name="name"></p><!-- 必須 -->
<p>会社名<input type="text" name="company"></p>
<p>メールアドレス<input type="text" name="e-mail"></p><!-- 必須 -->
<p>お問い合わせ内容</p>
<p><textarea name="contents" rows=5></textarea></p><!-- テキストエリア、必須 -->

<p>メルマガの種類</p><!-- チェックボックス -->
<p><input type="checkbox" name="genre" value="総合案内">総合案内</p>
<p><input type="checkbox" name="genre" value="セミナー案内">セミナー案内</p>
<p><input type="checkbox" name="genre" value="求人採用情報">求人採用情報</p>

<p>資料請求希望</p><!-- ラジオボタン -->
<p><input type="radio" name="資料" value="Yes">Yes</p>
<p><input type="radio" name="資料" value="No">No</p>

<p><input type="submit" value="送信">
</form>

</body>
</html>