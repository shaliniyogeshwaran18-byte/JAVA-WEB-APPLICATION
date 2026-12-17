package welcome;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/save")
public class SaveServlet extends HttpServlet {
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setContentType("text/html");
    Cookie c = new Cookie("username", request.getParameter("username"));
    response.addCookie(c);
    PrintWriter out = response.getWriter();
    out.println("<p>Name saved.</p><a href='welcome'>Go to Welcome</a>");
    out.println("<hr><small>Student: 721225ADDA54</small>");
  }
}