package com.codegnan.javawebapp14042026.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@WebServlet("/employeeslist")
@WebServlet(value = "/employeeslist", loadOnStartup = 1)
//public class EmployeesListServlet extends HttpServlet {
public class EmployeesListServlet extends GenericServlet {
	public EmployeesListServlet() {
		System.out.println("EmployeesListServlet()");
	}
	
	@Override
	public void init() throws ServletException {
		System.out.println("EmployeesListServlet: init()");
	}
	
	@Override
	public void destroy() {
		System.out.println("EmployeesListServlet: destroy()");
	}
	
	@Override
	//protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	public void service(ServletRequest req, ServletResponse resp) throws ServletException, IOException {
		
		System.out.println("EmployeesListServlet: service()");
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		out.println("<html>");
		out.println("<body bgcolor='yellow'>");
		
		out.println("<table border='1' width='100%'>");
		out.println("<tr>");
		out.println("<th>Employee ID</th>");
		out.println("<th>First Name</th>");
		out.println("<th>Last Name</th>");
		out.println("<th>Date of Joining</th>");
		out.println("<th>Email Address</th>");
		out.println("<th>Login Pass</th>");
		out.println("</tr>");
		
		Connection dbConn = null;
		Statement dbStmt = null;
		ResultSet dbRs = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root", "Dad143@sis");
			dbStmt =dbConn.createStatement();
			
			String sqlQuery = "SELECT * FROM employee";
			
			dbRs = dbStmt.executeQuery(sqlQuery);
			while(dbRs.next()) {
				out.println("<tr>");
				out.println("<td>" + dbRs.getInt(1) + "</td>");
				out.println("<td>" + dbRs.getString(2) + "</td>");
				out.println("<td>" + dbRs.getString(3) + "</td>");
				out.println("<td>" + dbRs.getString(4) + "</td>");
				out.println("<td>" + dbRs.getString(5) + "</td>");
				out.println("<td>" + dbRs.getString(6) + "</td>");
				out.println("</tr>");
			}
		} catch (ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			try {
				if (dbRs != null) {
					dbRs.close();
				}
				
				if (dbStmt != null) {
					dbStmt.close();
				}
				
				if (dbConn != null) {
					dbConn.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		
		out.println("</table>");
		out.println("</body>");
		out.println("</html>");
	}
}
