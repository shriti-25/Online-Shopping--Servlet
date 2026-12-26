import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;
import java.util.concurrent.*;

public class MyListener implements HttpSessionListener, ServletContextListener
{
    public void sessionCreated(HttpSessionEvent e)
    {
    }

    public void sessionDestroyed(HttpSessionEvent e)
    {
        HttpSession session = e.getSession();
        ServletContext ctx = session.getServletContext();
        String userId = (String) session.getAttribute("userId");

        ConcurrentHashMap<String, HttpSession> active =
            (ConcurrentHashMap<String, HttpSession>) ctx.getAttribute("activeUsers");

        if (userId != null && active != null)
        {
            active.remove(userId, session);
            System.out.println("Logged out / expired: " + userId);
        }
    }

    public void contextInitialized(ServletContextEvent e)
    {
        try
        {
            ServletContext ctx = e.getServletContext();
            String driver = ctx.getInitParameter("driver");
            String url = ctx.getInitParameter("url");
            String user = ctx.getInitParameter("user");
            String pass1 = ctx.getInitParameter("pass");
            Class.forName(driver);
            Connection c = DriverManager.getConnection(url, user, pass1);
            ctx.setAttribute("con", c);
            ctx.setAttribute("activeUsers", new ConcurrentHashMap<String, HttpSession>());
            System.out.println("Context Created - NEW VERSION (activeUsers map)");
        }
        catch (Exception se)
        {
            se.printStackTrace();
        }
    }

    public void contextDestroyed(ServletContextEvent e)
    {
        try
        {
            Connection c = (Connection) e.getServletContext().getAttribute("con");
            if (c != null)
            {
                c.close();
            }
        }
        catch (Exception ex)
        {
        }
    }
}
