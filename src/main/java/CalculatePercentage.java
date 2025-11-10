import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class CalculatePercentage extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String rollno = request.getParameter("rollno");
        String name = request.getParameter("name");
        String s1 = request.getParameter("sub1");
        String s2 = request.getParameter("sub2");
        String s3 = request.getParameter("sub3");

        if (rollno == null || name == null || s1 == null || s2 == null || s3 == null ||
            rollno.isEmpty() || name.isEmpty() || s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
            out.println("<h3 style='color:red;'>Error: Please fill all fields correctly!</h3>");
            return;
        }

        int sub1 = Integer.parseInt(s1);
        int sub2 = Integer.parseInt(s2);
        int sub3 = Integer.parseInt(s3);

        double percentage = (sub1 + sub2 + sub3) / 3.0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mvcdb", "root", "sasi");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO marks (rollno, name, sub1, sub2, sub3, percentage) VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, rollno);
            ps.setString(2, name);
            ps.setInt(3, sub1);
            ps.setInt(4, sub2);
            ps.setInt(5, sub3);
            ps.setDouble(6, percentage);
            ps.executeUpdate();

            out.println("<html><body style='font-family:Segoe UI; background:#f0f8ff; text-align:center;'>");
            out.println("<div style='margin:50px auto; width:400px; padding:20px; border-radius:10px; background:#fff; box-shadow:0 4px 10px rgba(0,0,0,0.2);'>");
            out.println("<h2 style='color:#007acc;'>Student Marks Report</h2>");
            out.println("<p><b>Roll No:</b> " + rollno + "</p>");
            out.println("<p><b>Name:</b> " + name + "</p>");
            out.println("<p><b>Total Marks:</b> " + (sub1 + sub2 + sub3) + "</p>");
            out.println("<p><b>Percentage:</b> " + String.format("%.2f", percentage) + "%</p>");
            out.println("<a href='marks.html' style='text-decoration:none; background:#007acc; color:white; padding:10px 20px; border-radius:8px;'>Back</a>");
            out.println("</div></body></html>");

            con.close();
        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
        }
    }
}
