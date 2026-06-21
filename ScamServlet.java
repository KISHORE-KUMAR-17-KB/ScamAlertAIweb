package com.scamalert;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ScamServlet")
public class ScamServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String message = request.getParameter("message");

        int score = ScamDetector.calculateRiskScore(message);

        String result = ScamDetector.detectScam(message);

        request.setAttribute("score", score);
        request.setAttribute("result", result);
        request.setAttribute("message", message);

        request.getRequestDispatcher("result.jsp")
               .forward(request, response);
        String recommendation;

        if(score >= 50)
        {
            recommendation =
            "Do not click suspicious links. Never share OTP or banking details.";
        }
        else if(score >= 20)
        {
            recommendation =
            "Verify sender identity before responding.";
        }
        else
        {
            recommendation =
            "No major threats detected.";
        }

        request.setAttribute("recommendation", recommendation);
    }
    
}