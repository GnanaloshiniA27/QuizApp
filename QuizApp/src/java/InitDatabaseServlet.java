import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/InitDatabaseServlet")
public class InitDatabaseServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter();
             Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            // Create users table
            stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "username TEXT UNIQUE," +
                    "password TEXT," +
                    "role TEXT)");

            // Create questions table
            stmt.execute("CREATE TABLE IF NOT EXISTS questions (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "question TEXT," +
                    "option1 TEXT," +
                    "option2 TEXT," +
                    "option3 TEXT," +
                    "option4 TEXT)");

            // Create answers table
            stmt.execute("CREATE TABLE IF NOT EXISTS answers (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "user_id INTEGER," +
                    "question_id INTEGER," +
                    "selected_option TEXT)");

            // Insert test admin user
            stmt.execute("INSERT OR IGNORE INTO users (username, password, role) " +
                    "VALUES ('admin', 'admin123', 'admin')");

            System.out.println("<h2>Database Initialized Successfully!</h2>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
