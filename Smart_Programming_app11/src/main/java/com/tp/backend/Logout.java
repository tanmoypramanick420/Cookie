package com.tp.backend;

import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/myLogout")
public class Logout extends HttpServlet {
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
		
		Cookie[] c = arg0.getCookies();
		for (Cookie ck: c) {
			if (ck.getName().equals("login-status")) {
				ck.setMaxAge(0);
				arg1.addCookie(ck);
			
			}
		}
		RequestDispatcher rd = arg0.getRequestDispatcher("/login.html");
		rd.forward(arg0, arg1);
	}
}
