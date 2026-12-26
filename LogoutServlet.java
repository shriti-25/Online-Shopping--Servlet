import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.util.concurrent.*;

public class LogoutServlet extends HttpServlet
{
    public void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException
    {
        HttpSession session = req.getSession(false);

        if (session != null)
        {
            String userId = (String) session.getAttribute("userId");
            ConcurrentHashMap<String, HttpSession> active =
                (ConcurrentHashMap<String, HttpSession>) getServletContext().getAttribute("activeUsers");
            if (userId != null && active != null)
            {
                active.remove(userId);
            }
            session.invalidate();
        }

        res.sendRedirect("index.html");
    }
}
