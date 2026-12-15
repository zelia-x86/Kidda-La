package dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import model.OrderDetail;

public class DeliveryConfirmDBAccessTest {

    // 検索結果がある場合
    @Test
    public void testSearchDeliveryByCustId() throws Exception {

        DeliveryConfirmDBAccess dao =
            new DeliveryConfirmDBAccess();

        ControlDBAccess db = new ControlDBAccess();

        int custId = 17;

        // テスト用データが存在しないことを確認
        assertEquals(0, countTestOrder(db));

        // 顧客17に未配送注文がないことを確認
        assertEquals(0, countActiveOrder(db, custId));

        try {
            // テスト用注文を登録
            insertTestOrder(db);

            // 配送確認処理
            ArrayList<OrderDetail> list =
                dao.searchDeliveryByCustId(custId);

            // 検索結果を確認
            assertNotNull(list);
            assertEquals(1, list.size());

            for (OrderDetail detail : list) {
                assertEquals(17,
                    detail.getCustomer().getCustId());

                assertEquals(1, detail.getStatus());
            }

        } finally {
            // テスト用注文を削除
            deleteTestOrder(db);
        }
    }

    // 検索結果がない場合
    @Test
    public void testSearchDeliveryByCustIdNoResult()
            throws Exception {

        DeliveryConfirmDBAccess dao =
            new DeliveryConfirmDBAccess();

        ControlDBAccess db = new ControlDBAccess();

        // CUSTID=4に未配送注文がないことを確認
        assertEquals(0, countActiveOrder(db, 4));

        ArrayList<OrderDetail> list =
            dao.searchDeliveryByCustId(4);

        assertNotNull(list);
        assertEquals(0, list.size());
    }

    // テスト用注文を登録
    private void insertTestOrder(ControlDBAccess db)
            throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "INSERT INTO ORDERDETAIL "
                + "(CUSTID, ITEMID, ORDERDATE, QUANTITY, TAXID, STATUS) "
                + "VALUES (17, 'D001', '2026-12-31', 3, 3, 1)"
            );

            stmt.executeUpdate();

        } finally {
            db.closeConnection(con);
        }
    }

    // テスト用注文の件数を確認
    private int countTestOrder(ControlDBAccess db)
            throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "SELECT COUNT(*) FROM ORDERDETAIL "
                + "WHERE CUSTID = 17 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-31' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
            );

            ResultSet rs = stmt.executeQuery();
            rs.next();

            return rs.getInt(1);

        } finally {
            db.closeConnection(con);
        }
    }

    // 顧客の未配送注文数を取得
    private int countActiveOrder(
            ControlDBAccess db, int custId) throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "SELECT COUNT(*) FROM ORDERDETAIL "
                + "WHERE CUSTID = ? AND STATUS = 1"
            );

            stmt.setInt(1, custId);

            ResultSet rs = stmt.executeQuery();
            rs.next();

            return rs.getInt(1);

        } finally {
            db.closeConnection(con);
        }
    }

    // テスト用注文を削除
    private void deleteTestOrder(ControlDBAccess db)
            throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "DELETE FROM ORDERDETAIL "
                + "WHERE CUSTID = 17 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-31' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
            );

            stmt.executeUpdate();

        } finally {
            db.closeConnection(con);
        }
    }
}