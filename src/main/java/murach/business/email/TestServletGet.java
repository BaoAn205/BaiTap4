package murach.business.email;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import murach.business.User;

@WebServlet("/test")
public class TestServletGet extends HttpServlet  {

    @Override
    protected void doGet(HttpServletRequest request, 
                          HttpServletResponse response) 
                          throws ServletException, IOException {

        String url = "/index.html";

        // get current action
        String action = request.getParameter("action");
        if (action == null) {
            action = "join";  // default action
        }

        // perform action and set URL to appropriate page
        if (action.equals("join")) {
            url = "/index.html";    // the "join" page
        } 
        else if (action.equals("add")) {                
            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("user");

            // nếu chưa có user trong session thì tạo mới từ request
            if (user == null) {
                String firstName = request.getParameter("firstName");
                String lastName = request.getParameter("lastName");
                String email = request.getParameter("email");
                String dob = request.getParameter("dob");
                String choice = request.getParameter("choice");
                String announce = request.getParameter("option1");
                String contact = request.getParameter("contact");

                user = new User(firstName, lastName, email, dob, choice, announce, contact);
                session.setAttribute("user", user);
            }

            // gắn user vào request để thanks2.jsp hiển thị
            request.setAttribute("user", user);

            url = "/thanks2.jsp";   // the "thanks" page
        }

        // forward request and response objects to specified URL
        getServletContext()
            .getRequestDispatcher(url)
            .forward(request, response);
    }
}
