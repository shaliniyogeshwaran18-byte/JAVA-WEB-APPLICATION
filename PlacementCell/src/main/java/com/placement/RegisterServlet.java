package com.placement;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
  private String v(String s) {
    return (s == null || s.trim().isEmpty()) ? "Not specified" : s;
  }
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    String[] sk = request.getParameterValues("skills");
    String skills = (sk == null) ? "Not specified" : String.join(", ", sk);

    out.println("<h2>Placement Registration Details</h2>");
    out.println("<table border='1' cellpadding='5'>");
    out.println("<tr><th>Field</th><th>Value</th></tr>");
    out.println("<tr><td>Name</td><td>" + v(request.getParameter("name")) + "</td></tr>");
    out.println("<tr><td>Register No</td><td>" + v(request.getParameter("regno")) + "</td></tr>");
    out.println("<tr><td>Email</td><td>" + v(request.getParameter("email")) + "</td></tr>");
    out.println("<tr><td>CGPA</td><td>" + v(request.getParameter("cgpa")) + "</td></tr>");
    out.println("<tr><td>Company</td><td>" + v(request.getParameter("company")) + "</td></tr>");
    out.println("<tr><td>Role</td><td>" + v(request.getParameter("role")) + "</td></tr>");
    out.println("<tr><td>Skills</td><td>" + skills + "</td></tr>");
    out.println("<tr><td>Remarks</td><td>" + v(request.getParameter("remarks")) + "</td></tr>");
    out.println("</table>");
    out.println("<p>Request method: <b>" + request.getMethod() + "</b></p>");
    out.println("<hr><small>Student: 721225ADDA54 | Server time: " + new java.util.Date() + "</small>");
  }
}