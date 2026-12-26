import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;
import java.util.concurrent.*;

public class LoginFilter implements Filter
{
    FilterConfig config;

    public void init(FilterConfig config) throws ServletException
    {
        this.config = config;
    }

    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws ServletException, IOException
    {
        String userId = req.getParameter("userId");
        String pass = req.getParameter("pass");
        HttpServletResponse rss = (HttpServletResponse) res;

        if (userId == null || pass == null)
        {
            rss.sendRedirect("index.html");
            return;
        }

        ServletContext ctx = config.getServletContext();
        try
        {
            Connection c = (Connection) ctx.getAttribute("con");
            PreparedStatement ps = c.prepareStatement(
                "select * from cust where userId = ? and pass = ?");
            ps.setString(1, userId);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            boolean valid = rs.next();
            rs.close();
            ps.close();

            if (!valid)
            {
                rss.sendRedirect("index.html");
                return;
            }

            ConcurrentHashMap<String, HttpSession> active =
                (ConcurrentHashMap<String, HttpSession>) ctx.getAttribute("activeUsers");

            boolean alreadyLoggedIn = false;
            HttpSession old = active.get(userId);
            if (old != null)
            {
                try
                {
                    old.getAttribute("userId");   // invalid session par exception aata hai
                    alreadyLoggedIn = true;
                }
                catch (IllegalStateException ex)
                {
                    active.remove(userId);        // purani session khatam ho chuki hai
                }
            }

            if (alreadyLoggedIn)
            {
                res.setContentType("text/html");
                PrintWriter out = res.getWriter();
                out.println("<html><body><h2>User Already Logged In</h2></body></html>");
                rss.setHeader("Refresh", "4;index.html");
            }
            else
            {
                chain.doFilter(req, res);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
            res.setContentType("text/html");
            PrintWriter out = res.getWriter();
            out.println("<html><body><h2>Something went wrong: " + e + "</h2></body></html>");
        }
    }

    public void destroy()
    {}
}
