package com.wipro.finance.service;

import java.sql.Date;
import java.util.List;

import com.wipro.finance.bean.TransactionBean;
import com.wipro.finance.dao.TransactionDAO;
import com.wipro.finance.util.InvalidInputException;

public class Administrator {

    TransactionDAO dao = new TransactionDAO();

    // Add Record
    public String addRecord(TransactionBean bean) {

        try {

            // Validation 1
            if (bean == null ||
                bean.getAccountHolder() == null ||
                bean.getTransType() == null ||
                bean.getTransDate() == null) {

                throw new InvalidInputException();
            }

            // Validation 2
            if (bean.getAccountHolder().length() < 2) {
                return "INVALID ACCOUNT HOLDER";
            }

            // Validation 3
            if (bean.getAmount() <= 0) {
                return "INVALID AMOUNT";
            }

            // Validation 4
            if (!(bean.getTransType().equalsIgnoreCase("Credit")
                    || bean.getTransType().equalsIgnoreCase("Debit"))) {

                return "INVALID TRANSACTION TYPE";
            }

            // Validation 5
            if (dao.recordExists(bean.getAccountHolder(),
                    bean.getTransDate())) {

                return "ALREADY EXISTS";
            }

            // Generate Transaction ID
            String transId = dao.generateTransID(
                    bean.getAccountHolder(),
                    bean.getTransDate());

            bean.setTransId(transId);

            // Insert Record
            return dao.createRecord(bean);

        }

        catch (InvalidInputException e) {
            return "INVALID INPUT";
        }

        catch (Exception e) {
            e.printStackTrace();
        }

        return "FAIL";
    }

    // View One Record
    public TransactionBean viewRecord(String accountHolder,
                                      Date transDate) {

        return dao.fetchRecord(accountHolder, transDate);

    }

    // View All Records
    public List<TransactionBean> viewAllRecords() {

        return dao.fetchAllRecords();

    }

}