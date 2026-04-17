package com.codegnan.javawebapp14042026.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignUpProcess extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");

		PrintWriter out = resp.getWriter();

		int employeeid = Integer.parseInt(req.getParameter("empid"));
		String firstName = req.getParameter("fname");
		String lastName = req.getParameter("lname");
		String dateOfJoining = req.getParameter("doj");
		String emailAddress = req.getParameter("emadd");
		String password = req.getParameter("lpass");

		Connection dbConn = null;
		PreparedStatement preStmt = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root", "Dad143@sis");
			String sql = "INSERT INTO employee_information VALUES(?,?,?,?,?,?)";
			preStmt = dbConn.prepareStatement(sql);

			preStmt.setInt(1, employeeid);
			preStmt.setString(2, firstName);
			preStmt.setString(3, lastName);
			preStmt.setString(4, dateOfJoining);
			preStmt.setString(5, emailAddress);
			preStmt.setString(6, password);

			int noOfRowsAffected = preStmt.executeUpdate();
			 if(noOfRowsAffected != 0) {
				out.println("<h2>");
				out.println("<font color='green'>");
				out.println("Congratulations! Sign Up Successful.");
				out.println("</font>");
				out.println("</h2>");
			}
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			out.println("<h2>");
			out.println("<font color='red'>");
			out.println("Something Went Wrong Please try again");
			out.println("</font>");
			out.println("</h2>");
			sqlEx.printStackTrace();
		} finally {
			try {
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
