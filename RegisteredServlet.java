import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;

public class RegisteredServlet extends HttpServlet
{
    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException
    {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<html><body><br><h1>Registered Successfully!! Login Now</h1>");
        out.println("<br><h2>Login page Reloading.....</h2></body></html>");
        res.setHeader("Refresh", "4;index.html");
    }
}
