<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Schedule 1-on-1 Session</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/styles.css">
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
</head>

<body>

	

	<div id="session-page">

		<h2 id="session-title">Schedule One-on-One Session</h2>

		<form id="session-form" action="scheduleSession" method="post">

			<!-- Lead Email -->
			<div class="form-group">
				<label>Email</label> <input type="email" name="email"
					placeholder="Enter email address"
					value="<%=request.getParameter("email") != null ? request.getParameter("email") : ""%>"
					required>
			</div>


			<!-- Mentor Selection -->
			<div class="form-group">
				<label>Mentor Name</label> <select name="mentorName" required>
					<option value="">Select Mentor</option>
					<option value="Anita Sharma">Anita Sharma</option>
					<option value="Priya Verma">Priya Verma</option>
					<option value="Neha Iyer">Neha Iyer</option>
					<option value="Kavya Reddy">Kavya Reddy</option>
				</select>
			</div>

			<!-- Meeting Link -->
			<div class="form-group">
				<label>Meeting Link</label> <input type="url" name="meetLink"
					placeholder="https://meet.google.com/xxx-xxxx-xxx" required>
			</div>

			<!-- Session Date & Time -->
			<div class="form-group">
				<label>Session Date & Time (1 Hour)</label> <input
					type="datetime-local" name="sessionTime" required>
			</div>


			<!-- Submit -->
			<div class="form-group">
				<button type="submit" class="schedule-btn">Schedule Session
				</button>
			</div>



		</form>

	</div>
	<%
	String alertType = (String) request.getAttribute("alertType");
	String alertMsg = (String) request.getAttribute("alertMsg");

	if (alertMsg != null) {
	%>
	<script>
    Swal.fire({
        icon: '<%=alertType%>',
        title: '<%="success".equals(alertType) ? "Success" : "Error"%>',
        text: '<%=alertMsg.replace("'", "\\'")%>',
        confirmButtonText: 'OK'
    }).then(() => {
        <%if ("success".equals(alertType)) {%>
            window.location.href = '<%=request.getContextPath()%>/existingleads';
        <%}%>
    });
</script>
	<%
	}
	%>


</body>
</html>
