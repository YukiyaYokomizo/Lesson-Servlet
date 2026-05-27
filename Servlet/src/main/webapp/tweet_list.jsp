<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="beans.Tweet, servlet.TweetListServlet, java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ツイート一覧</title>
<link rel="stylesheet" type="text/css" href="css/styles.css">
</head>
<body>
	<div class="container">
		<h1>ツイート一覧</h1>
		<%-- 新規投稿 --%>
		<p>
			<a href="new_tweet.jsp">新規投稿</a>
		</p>

		<%-- ツイート一覧の表示 --%>
	
		<ul class="tweet-list">
<!-- 教科書p253を真似しながらやってみたけどできない。。。 -->		
		<%List<Tweet> tweets =(List<Tweet>)request.getAttribute("tweets"); %>
		<% for (Tweet t :tweets){ %>
			<li>
				<div class="tweet-content">
					<p>
					<%=t.getContent();%>
					</p> <!-- ツイート内容 -->
					<p class="tweet-info">
					投稿者:<%=t.getAuthor()%>-投稿日時<%=t.getPostedAt();%>
					</p> <!-- 投稿者: author - 投稿日時: posted_at -->
				</div>
			</li>
		</ul>
	</div>
</body>
</html>