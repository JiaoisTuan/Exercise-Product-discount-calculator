package com.example.productdiscountcalculator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "DiscountCaculator", value = "/display-discount")
public class DiscountCaculator extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Float listPrice = Float.parseFloat(request.getParameter("Listprice"));
        Float discountAmout = Float.parseFloat(request.getParameter("Discountpercent"));
        String description = request.getParameter("description");
        Float calc = (listPrice * discountAmout) * 0.01f;
        Float discountPrice = listPrice - calc;
        PrintWriter writer = response.getWriter();
        writer.println("<html>");
        writer.println("<p> Description : " + description + "</p>");
        writer.println("<p> List Price : " +  listPrice + "</p>");
        writer.println("<p> Discount percent  : " +  discountAmout + "</p>");
        writer.println("<p> Result Discount Price  : " + discountPrice   + "</p>");

    }

}
