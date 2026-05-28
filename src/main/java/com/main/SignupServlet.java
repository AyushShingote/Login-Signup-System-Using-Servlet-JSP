package com.main;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/pattern2")
public class SignupServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		String user = req.getParameter("username");
		String email = req.getParameter("email");
		String pass = req.getParameter("password");

		PrintWriter out = resp.getWriter();

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/loginproject",
					"root",
					"@Yush2006");

			PreparedStatement ps = con.prepareStatement(
					"insert into users(username,email,password) values(?,?,?)");

			ps.setString(1, user);
			ps.setString(2, email);
			ps.setString(3, pass);

			int i = ps.executeUpdate();

			if(i > 0) {
				out.println("Signup Successful");
			}
			else {
				out.println("Signup Failed");
			}

		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
