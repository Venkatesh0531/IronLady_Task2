<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.ironlady.DAO.CompletedSessions" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Completed Sessions</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/styles.css">
</head>

<body>

<div class="completed-container">

	<h2 class="page-title">Completed Sessions</h2>

	<table class="completed-table">
		<thead>
			<tr class="table-head">
					<th>Name</th>
				<th>Email</th>
				<th>Phone</th>
				<th>Program</th>
				<th>Mentor</th>
				<th>Session Time</th>
				<th>Status</th>
			</tr>
		</thead>

		<tbody>
		<%
		List<CompletedSessions> list =
			(List<CompletedSessions>) request.getAttribute("allCompletedSessions");

		if (list != null && !list.isEmpty()) {
			for (CompletedSessions cs : list) {
		%>
			<tr class="table-row">
				<td><%= cs.getName() %></td>
				<td><%= cs.getEmail() %></td>
				<td><%= cs.getPhone() %></td>
				<td><%= cs.getProgram() %></td>
				<td><%= cs.getMentor_name() %></td>
				<td><%= cs.getDate_and_time() %></td>
				
				<td>
					<span class="status completed"><%= cs.getStatus() %></span>
				</td>
			</tr>
		<%
			}
		} else {
		%>
			<tr>
				<td colspan="6" class="no-data">No completed sessions found</td>
			</tr>
		<%
		}
		%>
		</tbody>
	</table>

	<a href="existingleads" class="back-btn">← Back to Leads</a>

</div>

</body>
</html>
