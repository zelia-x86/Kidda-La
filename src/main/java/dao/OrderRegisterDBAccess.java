/**
 * クラス名：	OrderRegisterDBAccess
 * 概要　　：	注文情報登録DAO
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Customer;
import model.Item;
import model.OrderDetail;
import model.Tax;

public class OrderRegisterDBAccess extends ControlDBAccess {

    public void registerOrder(ArrayList<OrderDetail> list) throws Exception {
        String sql = "INSERT INTO ORDERDETAIL VALUES(?, ?, ?, ?, ?, ?)";
        System.err.println("sql: " + sql);
        Connection con = this.createConnection();
        con.setAutoCommit(false);

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            for (OrderDetail orderDetail : list) {
                stmt.setInt(1, orderDetail.getCustomer().getCustId());
                stmt.setString(2, orderDetail.getItem().getItemId());
                stmt.setDate(3, Date.valueOf(orderDetail.getOrderDate()));
                stmt.setInt(4, orderDetail.getQuantity());
                stmt.setInt(5, orderDetail.getTax().getTaxId());
                stmt.setInt(6, orderDetail.getStatus());

                stmt.addBatch();
            }
            stmt.executeBatch();
            con.commit();
        } finally {
            if (con != null)
                closeConnection(con);
        }
    }
}
