package in.kce.wad.servlet;
import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import in.kce.wad.dao.UserDAO;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    String user = request.getParameter("username");
    String pass = request.getParameter("password");
    if (new UserDAO().login(user, pass)) {
      request.getSession().setAttribute("user", user);
      response.sendRedirect("home");
    } else {
      response.setContentType("text/html");
      PrintWriter out = response.getWriter();
      out.println("<p style='color:red'>Invalid username or password. Please try again.</p>");
      request.getRequestDispatcher("login.html").include(request, response);
    }
  }
}