package com.wipro.finance.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.finance.bean.TransactionBean;
import com.wipro.finance.util.DBUtil;

public class TransactionDAO {

    // Insert Record
    public String createRecord(TransactionBean bean) {

        Connection con = DBUtil.getDBConnection();

        try {

            String transId = generateTransID(bean.getAccountHolder(), bean.getTransDate());

            String sql = "INSERT INTO TRANSACTION_TB (TRANSID, ACCOUNTHOLDER, AMOUNT, TRANSDATE, TRANSTYPE, REMARK) VALUES (?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, transId);                     // TRANSID
            ps.setString(2, bean.getAccountHolder());     // ACCOUNTHOLDER
            ps.setDouble(3, bean.getAmount());            // AMOUNT (NUMBER)
            ps.setDate(4, bean.getTransDate());           // TRANSDATE (DATE)
            ps.setString(5, bean.getTransType().toLowerCase());         // TRANSTYPE
            ps.setString(6, bean.getRemarks());           // REMARK

            int x = ps.executeUpdate();


            if (x > 0)
                return transId;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "FAIL";
    }

    // Fetch one record
    public TransactionBean fetchRecord(String accountHolder, Date transDate) {

        TransactionBean bean = null;

        Connection con = DBUtil.getDBConnection();

        try {

            String sql = "SELECT * FROM TRANSACTION_TB WHERE ACCOUNTHOLDER=? AND TRANSDATE=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, accountHolder);
            ps.setDate(2, transDate);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                bean = new TransactionBean();

                bean.setTransId(rs.getString("TRANSID"));
                bean.setAccountHolder(rs.getString("ACCOUNTHOLDER"));
                bean.setTransDate(rs.getDate("TRANSDATE"));
                bean.setTransType(rs.getString("TRANSTYPE"));
                bean.setAmount(rs.getDouble("AMOUNT"));
                bean.setRemarks(rs.getString("REMARKS"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }

    // Generate Transaction ID
    public String generateTransID(String accountHolder, Date transDate) {

        String id = "";

        try {

            Connection con = DBUtil.getDBConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT TRANS_SEQ.NEXTVAL FROM DUAL");

            int seq = 0;

            if (rs.next()) {
                seq = rs.getInt(1);
            }

            DateFormat f = new SimpleDateFormat("yyyyMMdd");

            String date = f.format(transDate);

            String first = accountHolder.substring(0, 2).toUpperCase();

            id = date + first + seq;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return id;
    }

    // Check Record Exists
    public boolean recordExists(String accountHolder, Date transDate) {

        Connection con = DBUtil.getDBConnection();

        try {

            String sql = "SELECT * FROM TRANSACTION_TB WHERE ACCOUNTHOLDER=? AND TRANSDATE=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, accountHolder);
            ps.setDate(2, transDate);

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Fetch All Records
    public List<TransactionBean> fetchAllRecords() {

        List<TransactionBean> list = new ArrayList<TransactionBean>();

        Connection con = DBUtil.getDBConnection();

        try {

            String sql = "SELECT * FROM TRANSACTION_TB";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                TransactionBean bean = new TransactionBean();

                bean.setTransId(rs.getString("TRANSID"));
                bean.setAccountHolder(rs.getString("ACCOUNTHOLDER"));
                bean.setTransDate(rs.getDate("TRANSDATE"));
                bean.setTransType(rs.getString("TRANSTYPE"));
                bean.setAmount(rs.getDouble("AMOUNT"));
                bean.setRemarks(rs.getString("REMARKS"));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

}