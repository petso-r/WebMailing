package servlets;

import com.google.gson.Gson;
import controllers.EmailReader;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.EmailMessage;

import java.io.IOException;
import java.util.List;

@WebServlet("/inbox")
public class InboxServlet extends HttpServlet {
    private static final String EMAIL = "rohamarazafiarivony@gmail.com";
    private static final String PASSWORD = "fbuo sgsd vrzn ewuu";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("application/json");

        String from = req.getParameter("from"); // Seul paramètre requis

        try {
            List<EmailMessage> messages = EmailReader.readEmails(EMAIL, PASSWORD, from);
            String json = new Gson().toJson(messages);
            res.getWriter().write(json);
        } catch (Exception e) {
            res.setStatus(500);
            res.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
