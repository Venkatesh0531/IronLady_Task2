<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<title>Let's Connect</title>
<link rel="stylesheet" href="<%=request.getContextPath()%>/styles.css">
</head>

<body>

	<div class="container">
		<div class="show-leads"><a href="existingleads" class="back-btn">Show Leads →</a></div>
		<div>
			<h1>Let's Connect</h1>

			<form id="connectForm" action="connect" method="post">

				<div class="form-group">
					<label>Full Name <span>*</span></label> <input type="text"
						id="fullName" name="fullName"
						placeholder="Please enter your full name" required>
				</div>

				<div class="form-group">
					<label>Phone <span>*</span></label>
					<div class="phone-box">
						<select name="countryCode">
							<option value="+91">+91</option>
							<option value="+93">+93</option>
							<option value="+1">+1</option>
						</select> <input class="phone-number" type="text" id="phone" name="phone"
							placeholder="Please enter your phone" required>
					</div>
				</div>

				<div class="form-group">
					<label>Email <span>*</span></label> <input type="email" id="email"
						name="email" placeholder="Please enter your email" required>
				</div>

				<div class="form-group">
					<label>Program <span>*</span></label> <select id="program"
						name="program" required>
						<option value="">Please select here</option>
						<option>Iron Lady Leadership Master Class</option>
						<option>Leadership Essentials Program</option>
						<option>100 Board Members Program</option>
						<option>Master of Business Warfare</option>
						<option>Not Identified (Need help for Choosing)</option>
					</select>
				</div>

				<div class="form-group">
					<label>Anything that you want to let us know <span>*</span></label>
					<textarea id="message" name="message" required></textarea>
				</div>

				<input type="submit" value="Submit">

			</form>

		</div>
	</div>

	<%
	String msg = (String) request.getAttribute("msg");
	if (msg != null) {
	%>
	<script>
        alert("<%=msg%>
		");
	</script>
	<%
	}
	%>

</body>
</html>
