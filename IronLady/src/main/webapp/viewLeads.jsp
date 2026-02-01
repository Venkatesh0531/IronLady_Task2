<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>


<%@ page import="java.util.List"%>
<%@ page import="com.ironlady.DAO.Leads"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>All Leads</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/styles.css">
</head>

<body>

	<div id="leads-page">

		<h2 id="page-title">All Leads</h2>

		<div id="table-wrapper">
			<table id="leads-table">

				<thead id="table-head">
					<tr class="table-row header-row">
						<th class="col-name">Full Name</th>
						<th class="col-phone">Phone</th>
						<th class="col-email">Email</th>
						<th class="col-program">Program</th>
						<th class="col-message">Message</th>
						<th class="col-message">Status</th>
						<th class="col-actions">Actions</th>
					</tr>
				</thead>

				<tbody id="table-body">

					<%
					List<Leads> leads = (List<Leads>) request.getAttribute("leadsList");

					if (leads != null && !leads.isEmpty()) {
						for (Leads l : leads) {
					%>
					<tr class="table-row data-row">
						<td class="cell name"><%=l.getFullName()%></td>
						<td class="cell email"><%=l.getEmail()%></td>
						<td class="cell phone"><%=l.getPhone()%></td>
						<td class="cell program"><%=l.getProgram()%></td>
						<td class="cell message"><%=l.getMessage()%></td>
						<td class="cell status"><%=l.getStatus()%></td>

						<!-- Actions column (for future use) -->
						<td class="cell actions"><a
							href="createSession.jsp?email=<%=l.getEmail()%>"
							class="action-btn createSession-btn">Schedule Session</a>
							
							 <a
							href="sessionCompletedServlet?email=<%=l.getEmail()%>"
							class="action-btn markAsCompleted-btn">Mark as Completed</a> <a
							href="deleteLead?email=<%=l.getEmail()%>"
							class="action-btn delete-btn"
							onclick="return confirm('Are you sure you want to delete this lead?');">
								Delete </a></td>
					</tr>
					<%
					}
					} else {
					%>
					<tr class="table-row empty-row">
						<td class="cell empty-cell" colspan="6">No leads found</td>
					</tr>
					<%
					}
					%>

				</tbody>
			</table>

		</div>
		<a href="allCompletedSessions" class="back-btn"> Show Completed Sessions </a>
		<a href="index.jsp" class="back-btn">Create Lead → </a>
	</div>

</body>
</html>
