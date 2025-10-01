package com.tp.backend;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/myLog")
public class Login extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		service(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		service(req, resp);
	}
	@Override
	protected void service(HttpServletRequest arg0, HttpServletResponse arg1) throws ServletException, IOException {
		String mEmail = arg0.getParameter("email");
		String mPass = arg0.getParameter("password");
		String mCheck = arg0.getParameter("checkbox");
		
		if (mEmail.equals("tanmoy@gmail.com") && mPass.equals("1234")) {
			
			if (mCheck != null) {
				Cookie c = new Cookie("login-status", "true");
				c.setMaxAge(60*60);
				arg1.addCookie(c);
			}
			RequestDispatcher rd = arg0.getRequestDispatcher("/myProfile");
			rd.forward(arg0, arg1);
		}
		else {
			arg1.setContentType("text/html");
			PrintWriter out = arg1.getWriter();
			out.println("<h5 style=\"color: red;\">Invalid Username or password</h5>");
			RequestDispatcher rd = arg0.getRequestDispatcher("/login.html");
			rd.include(arg0, arg1);
		}
	}
}
