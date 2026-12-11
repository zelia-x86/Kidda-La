package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import model.Customer;

public class CustomerSearchDBAccess extends ControlDBAccess {
    public ArrayList<Customer> searchCustomerByTel (String tel) throws Exception {
        String sql = "SELECT * from CUSTOMER WHERE TEL = ?";
        Connection con = this.createConnection();
        ArrayList<Customer> ret = new ArrayList<>();
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, tel);
            ResultSet rs = stmt.executeQuery();
            while (rs.next() == true) {
                Customer cus = new Customer(
                    rs.getInt("CUSTID"),
                    rs.getString("CUSTNAME"),
                    rs.getString("KANA"),
                    rs.getString("TEL"),
                    rs.getString("ADDRESS")
                );
                ret.add(cus);
            }
        } catch (SQLException e) {
            throw new Exception("【エラー】\n顧客情報検索処理に失敗しました！\n管理者に連絡してください。");
        }
        this.closeConnection(con);
        return ret;
    }

    public ArrayList<Customer> searchCustomerByKana (String kana) throws Exception {
        String sql = "SELECT * from CUSTOMER WHERE KANA LIKE CONCAT('%', ? '%')";
        Connection con = this.createConnection();
        ArrayList<Customer> ret = new ArrayList<>();
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, kana);
            ResultSet rs = stmt.executeQuery();
            while (rs.next() == true) {
                Customer cus = new Customer(
                    rs.getInt("CUSTID"),
                    rs.getString("CUSTNAME"),
                    rs.getString("KANA"),
                    rs.getString("TEL"),
                    rs.getString("ADDRESS")
                );
                ret.add(cus);
            }
        } catch (SQLException e) {
            throw new Exception("【エラー】\n顧客情報検索処理に失敗しました！\n管理者に連絡してください。");
        }
        this.closeConnection(con);
        return ret;
    }

    public ArrayList<Customer> searchCustomer (String tel, String kana) throws Exception {
        String sql = "SELECT * from CUSTOMER WHERE TEL = ? AND KANA LIKE CONCAT('%', ? '%')";
        Connection con = this.createConnection();
        ArrayList<Customer> ret = new ArrayList<>();
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, tel);
            stmt.setString(2, kana);
            ResultSet rs = stmt.executeQuery();
            while (rs.next() == true) {
                Customer cus = new Customer(
                    rs.getInt("CUSTID"),
                    rs.getString("CUSTNAME"),
                    rs.getString("KANA"),
                    rs.getString("TEL"),
                    rs.getString("ADDRESS")
                );
                ret.add(cus);
            }
        } catch (SQLException e) {
            throw new Exception("【エラー】\n顧客情報検索処理に失敗しました！\n管理者に連絡してください。");
        }
        this.closeConnection(con);
        return ret;
    }

    public Customer searchCustomerById (int custId) throws Exception {
        String sql = "SELECT * from CUSTOMER WHERE CUSTID = ?;";
        Connection con = this.createConnection();
        Customer customer = null;
        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, custId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                customer = new Customer(
                    rs.getInt("CUSTID"),
                    rs.getString("CUSTNAME"),
                    rs.getString("KANA"),
                    rs.getString("TEL"),
                    rs.getString("ADDRESS")
                );
            }
        } catch (SQLException e) {
            throw new Exception("【エラー】\n顧客情報検索処理に失敗しました！\n管理者に連絡してください。");
        } finally {
            this.closeConnection(con);
        }
        return customer;
    }
}
