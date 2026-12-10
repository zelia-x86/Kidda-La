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
import java.util.Objects;

import model.Customer;
import model.Item;
import model.OrderDetail;
import model.Tax;

public class DeliveryConfirmDBAccess extends ControlDBAccess {

    public ArrayList<OrderDetail> searchDeliveryByCustId(int custId) throws Exception {
        String sql = """
            SELECT * FROM ORDERDETAIL od
                JOIN CUSTOMER c ON od.CUSTID = c.CUSTID
                JOIN ITEM i     ON od.ITEMID = i.ITEMID
                JOIN TAX t      ON od.TAXID = t.TAXID
                WHERE od.CUSTID = ? AND od.STATUS = 1
        """;
        System.err.println("sql: " + sql);
        Connection con = this.createConnection();
        ArrayList<OrderDetail> orderDetails = new ArrayList<>();

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, custId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Customer customer = new Customer(
                    rs.getInt("c.CUSTID"),
                    rs.getString("c.CUSTNAME"),
                    rs.getString("c.KANA"),
                    rs.getString("c.TEL"),
                    rs.getString("c.ADDRESS")
                );
                Item item = new Item(
                    rs.getString("i.ITEMID"),
                    rs.getString("i.ITEMNAME"),
                    rs.getString("i.SIZE"),
                    rs.getInt("i.PRICE")
                );
                Tax tax = new Tax(
                    rs.getInt("t.TAXID"),
                    rs.getDouble("t.RATE"),
                    Objects.toString(rs.getDate("ENDDATE"), null)
                );
                orderDetails.add(new OrderDetail(
                    rs.getInt("od.NO"),
                    customer,
                    item,
                    rs.getDate("od.ORDERDATE").toString(),
                    rs.getInt("od.QUANTITY"), 
                    tax,
                    rs.getInt("od.STATUS")));
            }
        } finally {
            if (con != null)
                closeConnection(con);
        }
        return orderDetails;
    }
}
