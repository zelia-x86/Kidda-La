package dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import model.Customer;
import model.Item;
import model.OrderDetail;
import model.Tax;

public class OrderRegisterDBAccessTest {

    @Test
    public void testRegisterOrder() throws Exception {

        OrderRegisterDBAccess dao =
            new OrderRegisterDBAccess();

        ControlDBAccess db = new ControlDBAccess();

        Customer customer =
            new Customer(1, null, null, null, null);

        Item item =
            new Item("D001", "コーラ", "NULL", 120);

        Tax tax =
            new Tax(3, 0.10, null);

        ArrayList<OrderDetail> list = new ArrayList<>();

        list.add(new OrderDetail(
            0,
            customer,
            item,
            "2026-12-26",
            3,
            tax,
            1
        ));

        // テスト実行前に同じテストデータが存在しないことを確認
        assertEquals(0, countOrder(db));

        // 注文登録
        dao.registerOrder(list);

        // 登録結果を確認
        assertEquals(1, countOrder(db));

        // 登録されたデータの内容を確認
        verifyOrder(db);
    }

    // テストデータが何件存在するか確認
    private int countOrder(ControlDBAccess db) throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "SELECT COUNT(*) FROM ORDERDETAIL "
                + "WHERE CUSTID = 1 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-26' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3 "
                + "AND STATUS = 1"
            );

            ResultSet rs = stmt.executeQuery();

            rs.next();

            return rs.getInt(1);

        } finally {
            db.closeConnection(con);
        }
    }

    // 登録された注文内容を確認
    private void verifyOrder(ControlDBAccess db) throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "SELECT * FROM ORDERDETAIL "
                + "WHERE CUSTID = 1 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-26' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3 "
                + "AND STATUS = 1"
            );

            ResultSet rs = stmt.executeQuery();

            assertTrue(rs.next());

            assertEquals(1, rs.getInt("CUSTID"));
            assertEquals("D001", rs.getString("ITEMID"));

            assertEquals(
                "2026-12-26",
                rs.getDate("ORDERDATE").toString()
            );

            assertEquals(3, rs.getInt("QUANTITY"));
            assertEquals(3, rs.getInt("TAXID"));
            assertEquals(1, rs.getInt("STATUS"));

        } finally {
            db.closeConnection(con);
        }
    }
}