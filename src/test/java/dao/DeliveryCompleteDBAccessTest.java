package dao;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.junit.jupiter.api.Test;

public class DeliveryCompleteDBAccessTest {

    @Test
    public void testCompleteDeliveryByCustId() throws Exception {

        DeliveryCompleteDBAccess dao =
            new DeliveryCompleteDBAccess();

        ControlDBAccess db = new ControlDBAccess();

        // テスト用データを登録
        insertTestOrder(db);

        try {
            // 配送完了前の状態を確認
            assertEquals(1, getStatus(db));

            // 配送完了処理
            int result = dao.completeDeliveryByCustId(17);

            // 更新件数を確認
            assertEquals(1, result);

            // STATUSが0になったことを確認
            assertEquals(0, getStatus(db));

        } finally {
            // テスト用データを削除
            deleteTestOrder(db);
        }
    }

    // テスト用注文データを登録
    private void insertTestOrder(ControlDBAccess db)
            throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "INSERT INTO ORDERDETAIL "
                + "(CUSTID, ITEMID, ORDERDATE, QUANTITY, TAXID, STATUS) "
                + "VALUES (17, 'D001', '2026-12-27', 3, 3, 1)"
            );

            stmt.executeUpdate();

        } finally {
            db.closeConnection(con);
        }
    }

    // テスト用注文のSTATUSを取得
    private int getStatus(ControlDBAccess db) throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "SELECT STATUS FROM ORDERDETAIL "
                + "WHERE CUSTID = 17 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-27' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
            );

            ResultSet rs = stmt.executeQuery();

            assertTrue(rs.next());

            return rs.getInt("STATUS");

        } finally {
            db.closeConnection(con);
        }
    }

    // テスト用注文データを削除
    private void deleteTestOrder(ControlDBAccess db)
            throws Exception {

        Connection con = db.createConnection();

        try {
            PreparedStatement stmt = con.prepareStatement(
                "DELETE FROM ORDERDETAIL "
                + "WHERE CUSTID = 17 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-27' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
            );

            stmt.executeUpdate();

        } finally {
            db.closeConnection(con);
        }
    }
}