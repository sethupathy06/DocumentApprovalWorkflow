<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.wipro.document.bean.DocumentBean"%>
<%@page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
	List<DocumentBean> list = (List<DocumentBean>)request.getAttribute("list");

	if (list == null || list.isEmpty()) {
	%>
	<h3>No records available!</h3>
	<%
	} else {
	%>
	<table border="1">
		<tr>
			<th>ID</th>
			<th>Title</th>
			<th>Type</th>
			<th>Submitter</th>
			<th>Date</th>
			<th>Status</th>
			<th>Remarks</th>
		</tr>
		<%
		for (DocumentBean b : list) {
		%>
		<tr>
			<td><%=b.getDocumentId()%></td>
			<td><%=b.getTitle()%></td>
			<td><%=b.getType()%></td>
			<td><%=b.getSubmitter()%></td>
			<td><%=b.getSubmitDate()%></td>
			<td><%=b.getStatus()%></td>
			<td><%=b.getRemarks()%></td>
		</tr>
		<%
		}
		%>
	</table>
	<%
	}
	%>

	<a href="menu.html">Back</a>
</body>
</html>