
package com.biki.cookie;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class loginservice extends HttpServlet
{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        
        String email2=req.getParameter("email1");
        String pass2=req.getParameter("pass1");
        String remember2=req.getParameter("remember1");
        
        
        if ("biki@gmail.com".equals(email2) && "biki123".equals(pass2))
        {
            //add cookie that  means if we checked remember me then store the cookie
            if(compare(remember2, "selected"))
            {
                Cookie ck1=new Cookie("username", email2);//store email1 value inside username
                 ck1.setMaxAge(60*60*24*365);  //create persistant cookie
                 resp.addCookie(ck1);            //store the cookie inside response object
                
                   Cookie ck2=new Cookie("status", "true");
                   ck2.setMaxAge(60*60*24*365); 
                    resp.addCookie(ck2);
                   
                   
                   
            }
            
            resp.sendRedirect("profile");
        
        }
        else
        {
           out.println("emeil and passwword did not matched");
             RequestDispatcher rd=req.getRequestDispatcher("login.html");
              rd.include(req, resp);
         
        }
        
    }
    
    //create a method to compare the remember value
      public static boolean compare(String str1,String str2)
      {
        return (str1==null ? str2==null : str1.equals(str2));
      }     
    
    
}
