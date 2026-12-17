package tracking;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/review")
public class ReviewServlet extends HttpServlet {

  protected void doPost(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    HttpSession session = request.getSession(false);

    if (session == null || session.getAttribute("cname") == null) {
      out.println("<p>Session expired - start again</p><a href='step1.html'>Start</a>");
      out.println("<hr><small>Student: YOUR_REG_NO</small>");
      return;
    }
    session.setAttribute("aptitude", request.getParameter("aptitude"));
    session.setAttribute("technical", request.getParameter("technical"));
    session.setAttribute("hr", request.getParameter("hr"));

    out.println("<h2>Your Interview Feedback</h2><table border='1' cellpadding='5'>");
    out.println("<tr><th>Candidate</th><td>" + session.getAttribute("cname") + "</td></tr>");
    out.println("<tr><th>Company</th><td>" + session.getAttribute("company") + "</td></tr>");
    out.println("<tr><th>Aptitude</th><td>" + session.getAttribute("aptitude") + "</td></tr>");
    out.println("<tr><th>Technical</th><td>" + session.getAttribute("technical") + "</td></tr>");
    out.println("<tr><th>HR</th><td>" + session.getAttribute("hr") + "</td></tr>");
    out.println("<tr><th>Session ID</th><td>" + session.getId() + "</td></tr></table>");
    out.println("<p><a href='review'>Logout</a></p>");
    out.println("<hr><small>Student: 721225ADDA54</small>");
  }

  protected void doGet(HttpServletRequest request, HttpServletResponse response)
      throws ServletException, IOException {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    HttpSession session = request.getSession(false);
    if (session != null) session.invalidate();
    out.println("<p>You have logged out</p><a href='step1.html'>Go to step1</a>");
    out.println("<hr><small>Student: 721225ADDA54</small>");
  }
}