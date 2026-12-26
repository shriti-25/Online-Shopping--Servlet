import java.sql.*;
import java.io.*;
import java.util.*;

public class TableCreate
{
    public static void createTab(String path)
    {
        try
        {
            FileInputStream fn = new FileInputStream(path);
            byte br[] = new byte[fn.available()];
            fn.read(br);
            fn.close();
            String data = new String(br);
            StringTokenizer str = new StringTokenizer(data, "/");
            Connection con = ConnectionProvider.getConn();
            Statement stm = con.createStatement();
            while (str.hasMoreTokens())
            {
                String query = str.nextToken();
                if (query.trim().equals("stop"))
                {
                    break;
                }
                try
                {
                    stm.executeUpdate(query);
                    System.out.println("Created: " + query.trim());
                }
                catch (SQLException se)
                {
                    // ORA-00955: table pehle se bana hua hai, aage badho
                    if (se.getErrorCode() == 955)
                    {
                        System.out.println("Table already exists, skipping.");
                    }
                    else
                    {
                        se.printStackTrace();
                    }
                }
            }
            stm.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
