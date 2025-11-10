import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class ViewMarks extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body style='font-family:Segoe UI; background:#e8f0ff;'>");
        out.println("<h2 style='text-align:center;color:#007acc;'>All Student Records</h2>");
        out.println("<table border='1' width='80%' align='center' style='border-collapse:collapse;text-align:center;background:#fff;'>");
        out.println("<tr style='background:#007acc;color:white;'><th>Roll No</th><th>Name</th><th>Sub1</th><th>Sub2</th><th>Sub3</th><th>Percentage</th></tr>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mvcdb", "root", "sasi");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM marks");

            while (rs.next()) {
                out.println("<tr><td>" + rs.getString("rollno") + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getInt("sub1") + "</td>");
                out.println("<td>" + rs.getInt("sub2") + "</td>");
                out.println("<td>" + rs.getInt("sub3") + "</td>");
                out.println("<td>" + rs.getDouble("percentage") + "%</td></tr>");
            }
            out.println("</table><br><center><a href='marks.html' style='text-decoration:none;background:#007acc;color:white;padding:10px 20px;border-radius:8px;'>Back</a></center>");
            out.println("</body></html>");
            con.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red;text-align:center;'>Error: " + e.getMessage() + "</h3>");
        }
    }
}
