package com.biki.cookie;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;


public class logout extends HttpServlet
{

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
    {
        //delete the cookie
        Cookie[] ck=req.getCookies();
        
        for(Cookie c:ck){
        
            c.setMaxAge(0);
             resp.addCookie(c);
        }
        resp.sendRedirect("login.html");
    }
        
    
}
