<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="MainServlet" method="post">


		<p>Title:</p>
		<input type="text" name="title" /><br>
		<br>
		<p>Submit Date:</p>
		<input type="date" name="submitDate" /><br>
		<br>

		<button type="submit">View</button>
		<input type="hidden" name="operation" value="viewRecord" />
	</form>
</body>
</html>