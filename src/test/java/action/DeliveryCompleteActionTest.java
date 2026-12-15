package action;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.junit.jupiter.api.Test;

public class DeliveryCompleteActionTest {

    private static final String URL =
        "jdbc:mysql://localhost:65534/KIDDA_LA";

    private static final String USER = "user1";
    private static final String PASSWORD = "pass1";

    @Test
    public void testExecute() throws Exception {

        DeliveryCompleteAction action =
            new DeliveryCompleteAction();

        // テスト対象の顧客ID
        int custId = 5;

        // テスト用データが存在しないことを確認
        assertEquals(0, countTestOrder());

        // 顧客5の未配送注文がないことを確認
        assertEquals(0, countActiveOrder(custId));

        boolean inserted = false;

        try {
            // テスト用注文データを登録
            insertTestOrder();
            inserted = true;

            // 配送完了処理
            int result = action.execute(custId);

            // 更新件数を確認
            assertEquals(1, result);

            // STATUSが0になったことを確認
            assertEquals(0, getTestOrderStatus());

        } finally {

            // テスト用データだけを削除
            if (inserted) {
                deleteTestOrder();
            }
        }
    }

    // DB接続
    private Connection createConnection() throws Exception {

        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }

    // テスト用注文データを登録
    private void insertTestOrder() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "INSERT INTO ORDERDETAIL "
                + "(CUSTID, ITEMID, ORDERDATE, QUANTITY, TAXID, STATUS) "
                + "VALUES (5, 'D001', '2026-12-29', 3, 3, 1)"
             )) {

            stmt.executeUpdate();
        }
    }

    // 顧客の未配送注文数を取得
    private int countActiveOrder(int custId) throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "SELECT COUNT(*) FROM ORDERDETAIL "
                + "WHERE CUSTID = ? AND STATUS = 1"
             )) {

            stmt.setInt(1, custId);

            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    // テスト用注文の件数を確認
    private int countTestOrder() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "SELECT COUNT(*) FROM ORDERDETAIL "
                + "WHERE CUSTID = 5 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-29' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
             );
             ResultSet rs = stmt.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }

    // テスト用注文のSTATUSを取得
    private int getTestOrderStatus() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "SELECT STATUS FROM ORDERDETAIL "
                + "WHERE CUSTID = 5 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-29' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
             );
             ResultSet rs = stmt.executeQuery()) {

            assertTrue(rs.next());

            return rs.getInt("STATUS");
        }
    }

    // テスト用注文を削除
    private void deleteTestOrder() throws Exception {

        try (Connection con = createConnection();
             PreparedStatement stmt = con.prepareStatement(
                "DELETE FROM ORDERDETAIL "
                + "WHERE CUSTID = 5 "
                + "AND ITEMID = 'D001' "
                + "AND ORDERDATE = '2026-12-29' "
                + "AND QUANTITY = 3 "
                + "AND TAXID = 3"
             )) {

            stmt.executeUpdate();
        }
    }
}