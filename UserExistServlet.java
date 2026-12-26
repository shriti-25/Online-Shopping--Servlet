import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;

public class UserExistServlet extends HttpServlet
{
    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException
    {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<html><body><br><h1>User Already Exist!! Try Again</h1>");
        out.println("<br><h2>Registration page Reloading.....</h2></body></html>");
        res.setHeader("Refresh", "4;register.html");
    }
}
