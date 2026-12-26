import javax.servlet.http.*;
import javax.servlet.*;
import java.io.*;
import java.sql.*;

public class RegisterFilter implements Filter
{
    FilterConfig config;

    public void init(FilterConfig config) throws ServletException
    {
        this.config = config;
    }

    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws ServletException, IOException
    {
        String userId = req.getParameter("userId");
        String pass = req.getParameter("pass");
        String repass = req.getParameter("repass");

        if (userId == null || pass == null || repass == null)
        {
            ((HttpServletResponse) res).sendRedirect("register.html");
            return;
        }

        if (pass.equals(repass))
        {
            ServletContext ctx = config.getServletContext();
            try
            {
                Connection c = (Connection) ctx.getAttribute("con");

                PreparedStatement ps = c.prepareStatement("select * from cust where userId = ?");
                ps.setString(1, userId);
                ResultSet rs = ps.executeQuery();
                boolean exists = rs.next();
                rs.close();
                ps.close();

                if (exists)
                {
                    req.getRequestDispatcher("/userexist").forward(req, res);
                }
                else
                {
                    PreparedStatement ins = c.prepareStatement("insert into cust values(?,?,'F')");
                    ins.setString(1, userId);
                    ins.setString(2, pass);
                    ins.executeUpdate();
                    ins.close();

                    req.getRequestDispatcher("/registered").forward(req, res);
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
        else
        {
            res.setContentType("text/html");
            PrintWriter out = res.getWriter();
            out.println("<html><body><br><h1>Password and ReEnterd Password did not match!! Try Again</h1>");
            out.println("<br><h2>Registration page Reloading.....</h2></body></html>");
            HttpServletResponse rss = (HttpServletResponse) res;
            rss.setHeader("Refresh", "4;register.html");
        }
    }

    public void destroy()
    {}
}
