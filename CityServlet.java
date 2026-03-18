package com.txt;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CityServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Get name from request attribute
        String name = (String) request.getAttribute("name");

        // Get city from request parameter
        String city = request.getParameter("city");

        out.println("<h2>Servlet Chaining Result</h2>");
        out.println("<h3>Name: " + name + "</h3>");
        out.println("<h3>City: " + city + "</h3>");
    }
}