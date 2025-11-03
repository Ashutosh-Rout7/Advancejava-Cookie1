
package com.biki.cookie;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

//this servlet only use to345th check the cookies status if cookie add or not so we add cookie in loginservice
public class firstservlet extends HttpServlet
{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
        //get the cookie 
          resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();
        
        //add logic
        int val=0;
        Cookie ck[]=req.getCookies();
        
        for(Cookie c:ck){
            //out.println(c.getName()+" : "+c.getValue());
            
            
            //
            if(c.getName().equals("status"))
            {
              val=1;  //that means cookie get
            } 
                      
        }
        if(val==1)
        {
           //if get cookie value then it goes to the profile page
            resp.sendRedirect("profile");
        }  
        else{
        //other wise it goes to the login page
        
        resp.sendRedirect("login.html");
        }
        
        

    }
    
}
