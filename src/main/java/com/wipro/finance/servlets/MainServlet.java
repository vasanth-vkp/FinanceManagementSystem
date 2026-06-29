package com.wipro.finance.servlets;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.finance.bean.TransactionBean;
import com.wipro.finance.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    Administrator admin = new Administrator();

    // Add Transaction Record
    public String addRecord(HttpServletRequest request) {

        TransactionBean bean = new TransactionBean();

        bean.setAccountHolder(request.getParameter("accountHolder"));
        bean.setTransType(request.getParameter("transType"));
        bean.setAmount(Double.parseDouble(request.getParameter("amount")));
        bean.setRemarks(request.getParameter("remarks"));

        Date transDate = Date.valueOf(request.getParameter("transDate"));
        bean.setTransDate(transDate);

        return admin.addRecord(bean);
    }

    // View One Record
    public TransactionBean viewRecord(HttpServletRequest request) {

        String accountHolder = request.getParameter("accountHolder");
        Date transDate = Date.valueOf(request.getParameter("transDate"));

        return admin.viewRecord(accountHolder, transDate);
    }

    // View All Records
    public List<TransactionBean> viewAllRecords(HttpServletRequest request) {

        return admin.viewAllRecords();
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String operation = request.getParameter("operation");

        if (operation.equals("newRecord")) {

            String status = addRecord(request);

            if (status.equals("FAIL")) {

                response.sendRedirect("error.html");

            } else {

                response.sendRedirect("success.html");
            }

        }

        else if (operation.equals("viewRecord")) {

            TransactionBean bean = viewRecord(request);

            if (bean == null) {

                request.setAttribute("message",
                        "No matching records exists! Please try again!");

            } else {

                request.setAttribute("bean", bean);
            }

            RequestDispatcher rd =
                    request.getRequestDispatcher("displayTransaction.jsp");

            rd.forward(request, response);

        }

        else if (operation.equals("viewAllRecords")) {

            List<TransactionBean> list = viewAllRecords(request);

            if (list.isEmpty()) {

                request.setAttribute("message",
                        "No records available!");

            } else {

                request.setAttribute("list", list);
            }

            RequestDispatcher rd =
                    request.getRequestDispatcher("displayAllTransactions.jsp");

            rd.forward(request, response);
        }
    }
}