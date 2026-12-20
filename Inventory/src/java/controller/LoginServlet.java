/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import bean.LoginBean;
import dao.LoginDao;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 *
 * @author Gunn
 */
public class LoginServlet extends HttpServlet {


    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Get username and password from login.jsp
        String userName = request.getParameter("username");
        String password = request.getParameter("password");

        // Create LoginBean object
        LoginBean loginBean = new LoginBean();

        loginBean.setUsername(userName);
        loginBean.setPassword(password);

        // Create LoginDao object
        LoginDao loginDao = new LoginDao();

        // Validate user
        String userValidate =
                loginDao.authenticateUser(loginBean);

        if (userValidate.equals("SUCCESS")) {

            HttpSession session = request.getSession();
        session.setAttribute("userName", userName);

        request.getRequestDispatcher("/home.jsp")
               .forward(request, response);

        } else {

            request.setAttribute("errMessage", userValidate);

            request.getRequestDispatcher("/login.jsp")
                   .forward(request, response);
        }
    }
}

   