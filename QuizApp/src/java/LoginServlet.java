import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        if (role != null) {
            if (role.equals("student")) {
                response.sendRedirect("studentDashboard.jsp");
            } 
            else if (role.equals("admin")) {
                response.sendRedirect("adminDashboard.jsp");
            } 
            else if (role.equals("generator")) {
                response.sendRedirect("generatorDashboard.jsp");
            } 
            else {
                response.sendRedirect("index.jsp");
            }
        } else {
            response.sendRedirect("index.jsp");
        }
    }
}
