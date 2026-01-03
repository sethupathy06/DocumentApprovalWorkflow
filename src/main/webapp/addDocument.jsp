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
		<h1>Enter document details</h1>
		<table>
			<tr>
				<td><label>Title:</label></td>
				<td><input type="text" name="title"></td>
			</tr>

			<tr>
				<td><label>Type:</label></td>
				<td><input type="text" name="type"></td>
			</tr>

			<tr>
				<td><label>Submitter</label></td>
				<td><input type="text" name="submitter"></td>
			</tr>

			<tr>
				<td><label>Submitted Date:</label></td>
				<td><input type="date" name="submitDate"></td>
			</tr>

			<tr>
				<td><label>Status:</label></td>
				<td><input type="text" name="status"></td>
			</tr>

			<tr>
				<td><label>Remarks:</label></td>
				<td><input type="text" name="remarks"></td>
			</tr>
			<tr>
				<td><button type="submit">Submit</button></td>
			</tr>
		</table>
		<input type="hidden" name="operation" value="newRecord"/>
	</form>
	<a href="menu.html">back</a>
</body>
</html>