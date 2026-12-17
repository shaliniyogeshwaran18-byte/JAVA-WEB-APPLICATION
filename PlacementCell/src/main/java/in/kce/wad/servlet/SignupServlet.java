package in.kce.wad.servlet;
import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    User u = new User();
    u.setUsername(request.getParameter("username"));
    u.setPassword(request.getParameter("password"));
    u.setEmail(request.getParameter("email"));
    boolean ok = new UserDAO().register(u);

    out.println("<html><head><style>");
    out.println("body{font-family:Arial,sans-serif;background:#eef2f7;padding:30px;}");
    out.println(".card{background:#fff;max-width:420px;margin:auto;padding:25px;border-radius:10px;box-shadow:0 2px 8px rgba(0,0,0,.15);}");
    out.println("h2{color:#1f5c8b;margin-top:0;}");
    out.println("a{color:#1a5fb4;}");
    out.println(".foot{font-size:11px;color:#888;border-top:1px solid #ddd;margin-top:20px;padding-top:8px;}");
    out.println("</style></head><body><div class='card'>");
    out.println("<h2>Sign Up</h2>");
    if (ok) {
      out.println("<p style='color:green;font-weight:bold'>Sign-up successful</p>");
      out.println("<a href='login.html'>Go to Login</a>");
    } else {
      out.println("<p style='color:#c0392b;font-weight:bold'>Username already exists</p>");
      out.println("<a href='signup.html'>Try again</a>");
    }
    out.println("<div class='foot'>Student: 721225ADDA54</div>");
    out.println("</div></body></html>");
  }
}