package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import javax.servlet.http.*;
import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    if (session == null || session.getAttribute("user") == null) {
      response.sendRedirect("login.html");
      return;
    }
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    out.println("<html><head><style>");
    out.println("body{font-family:Arial,sans-serif;background:#eef2f7;margin:0;padding:30px;}");
    out.println(".card{background:#fff;max-width:600px;margin:auto;padding:25px;border-radius:10px;box-shadow:0 2px 8px rgba(0,0,0,.15);}");
    out.println("h2{color:#1f5c8b;margin-top:0;}");
    out.println(".ok{color:green;font-weight:bold;}");
    out.println("table{border-collapse:collapse;width:100%;margin-top:10px;}");
    out.println("th{background:#dce6f1;text-align:left;}");
    out.println("th,td{border:1px solid #999;padding:6px 10px;font-size:14px;}");
    out.println("a{color:#1a5fb4;}");
    out.println(".foot{font-size:11px;color:#888;border-top:1px solid #ddd;margin-top:20px;padding-top:8px;}");
    out.println("</style></head><body><div class='card'>");

    out.println("<h2>Welcome, " + session.getAttribute("user") + "!</h2>");
    out.println("<p class='ok'>Login successful.</p>");
    out.println("<b>Registered Users</b>");
    out.println("<table><tr><th>ID</th><th>Username</th><th>Email</th><th>Created</th></tr>");
    for (User u : new UserDAO().getAllUsers()) {
      out.println("<tr><td>" + u.getId() + "</td><td>" + u.getUsername() + "</td><td>"
        + u.getEmail() + "</td><td>" + u.getCreated() + "</td></tr>");
    }
    out.println("</table>");
    out.println("<p><a href='logout'>Logout</a></p>");
    out.println("<div class='foot'>Student: 721225ADDA54 | Server time: " + new java.util.Date() + "</div>");
    out.println("</div></body></html>");
  }
}