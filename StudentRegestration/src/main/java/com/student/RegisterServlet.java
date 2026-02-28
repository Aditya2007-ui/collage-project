package com.student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("studentName");
        String email = request.getParameter("studentEmail");
        String number =request.getParameter("phone no.");
        String course = request.getParameter("course");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db", "root", "password");
            
            PreparedStatement ps = con.prepareStatement("insert into students(name, email, course) values(?,?,?)");
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, number);
            ps.setString(4, course);
            ps.executeUpdate();
            
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body style='font-family: Arial; text-align: center;'>");
        out.println("<h2>Data Linked and Saved to Database!</h2>");
        out.println("<p>Student: " + name + "</p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}