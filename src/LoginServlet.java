import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        if (password.length() < 8) {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("Hello " + username + ", your password is weak. Try a strong one.");
            out.close();
        } else {
            response.sendRedirect("https://www.google.com");
        }
    }
}