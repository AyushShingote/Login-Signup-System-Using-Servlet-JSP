<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Signup Form</h2>

<form action="pattern2" method="post">

    Username :
    <input type="text" name="username">
    <br><br>

    Email :
    <input type="email" name="email">
    <br><br>

    Password :
    <input type="password" name="password">
    <br><br>

    <input type="submit" name="signup" value="Signup">

</form>
<div>
    Already have account ?
    <a href="login.jsp">Login</a>
</div>
</body>
</html>