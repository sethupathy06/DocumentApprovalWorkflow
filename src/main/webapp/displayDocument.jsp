<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="com.wipro.document.bean.DocumentBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
    DocumentBean bean = (DocumentBean) request.getAttribute("bean");
    if (bean == null) {
%>
    <h3>No matching records exists! Please try again!</h3>
<%
    } else {
%>
    <h3>Document Details</h3>
    ID: <%= bean.getDocumentId() %><br>
    Title: <%= bean.getTitle() %><br>
    Type: <%= bean.getType() %><br>
    Submitter: <%= bean.getSubmitter() %><br>
    Date: <%= bean.getSubmitDate() %><br>
    Status: <%= bean.getStatus() %><br>
    Remarks: <%= bean.getRemarks() %><br>
<%
    }
%>

<a href="menu.html">Back</a>
</body>
</html>