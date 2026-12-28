
<%@ page import="in.kce.wad.model.Rental" %>
<%@ page import="in.kce.wad.dao.RentalDAO" %>

<%
request.setCharacterEncoding("UTF-8");

try {

    String carModel = request.getParameter("carModel");
    int days = Integer.parseInt(request.getParameter("days"));
    double rate = Double.parseDouble(request.getParameter("rate"));
    String driver = request.getParameter("driver");

    Rental r = new Rental(carModel, days, rate, driver);

    RentalDAO dao = new RentalDAO();

    boolean saved = dao.insertRental(r);

    if(saved) {
        response.sendRedirect("list.jsp");
        return;
    } else {
        out.println("Record insertion failed!");
    }

} catch(Exception e) {
    out.println("Error: " + e.getMessage());
    e.printStackTrace();
}
%>
