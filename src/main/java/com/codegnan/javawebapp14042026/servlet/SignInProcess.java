package com.codegnan.javawebapp14042026.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/signin")
public class SignInProcess extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");

		PrintWriter out = resp.getWriter();

		
		String emailAddress = req.getParameter("emadd");
		String password = req.getParameter("lpass");

		Connection dbConn = null;
		PreparedStatement preStmt = null;
		ResultSet dbRes = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root", "Dad143@sis");
			String sql = "SELECT first_name, last_name FROM employee_information WHERE email_address=? AND login_password=?";
			preStmt = dbConn.prepareStatement(sql);

			
			preStmt.setString(1, emailAddress);
			preStmt.setString(2, password);

			dbRes = preStmt.executeQuery();
			if(dbRes.next()) {
				out.println("<h2>");
				out.println("<font color='green'>");
				out.println("Welcome " + dbRes.getString(1) + " " + dbRes.getString(2));
				out.println("</font>");
				out.println("</h2>");
			}else {
				out.println("<h2>");
				out.println("<font color='red'>");
				out.println("Invalid Access");
				out.println("</font>");
				out.println("</h2>");
				out.print("<a href='signin-form.html'>Try again</a>");
				
			}
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if(dbRes != null) {
					dbRes.close();
				}
				if (preStmt != null) {
					preStmt.close();
				}
				if (dbConn != null) {
					dbConn.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}

	}

}
