/**
 * クラス名：	DeliveryConfirmDBAccess
 * 概要　　：	配達確認DAO
 * 作成者名：
 * 作成日　：
 * 修正者名：
 * 修正日　：
 */

package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.mysql.cj.protocol.Resultset;

import model.OrderDetail;

public class DeliveryConfirmDBAccess extends ControlDBAccess {

    public ArrayList<OrderDetail> searchDeliveryByCustId(int custId) throws Exception {
        String sql = "SELECT * FROM ORDERDETAIL WHERE CUSTID = ?";
        System.err.println("sql: " + sql);
        Connection con = this.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, custId);
            ResultSet rs = stmt.executeQuery();

            ArrayList<OrderDetail> orderDetails = new ArrayList<>();

            while (rs.next()) {
            }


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

        return null;
    }
}
