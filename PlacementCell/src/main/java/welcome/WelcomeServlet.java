package welcome;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    String user = null;
    int visits = 0;
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
      for (Cookie c : cookies) {
        if (c.getName().equals("username")) user = c.getValue();
        if (c.getName().equals("visits")) visits = Integer.parseInt(c.getValue());
      }
    }
    if (user == null) {
      out.println("<h3>Hello, Guest!</h3><a href='name.html'>Enter your name</a>");
    } else {
      visits++;
      response.addCookie(new Cookie("visits", String.valueOf(visits)));
      out.println("<h3>Welcome back, " + user + "!</h3>");
      out.println("<p>You have visited this page " + visits + " times.</p>");
    }
    out.println("<hr><small>Student: 721225ADDA54 | Server time: " + new java.util.Date() + "</small>");
  }
}